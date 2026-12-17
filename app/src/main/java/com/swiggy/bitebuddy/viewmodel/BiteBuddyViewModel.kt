package com.swiggy.bitebuddy.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swiggy.bitebuddy.data.MockRepository
import com.swiggy.bitebuddy.model.AvailabilityFilter
import com.swiggy.bitebuddy.model.BiteDraft
import com.swiggy.bitebuddy.model.BitePost
import com.swiggy.bitebuddy.model.BiteStatus
import com.swiggy.bitebuddy.model.ChatMessage
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.model.PrivacySettings
import com.swiggy.bitebuddy.model.StudentProfile
import com.swiggy.bitebuddy.model.UserProfile
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class BiteBuddyUiState(
    val isOnboardingComplete: Boolean = false,
    val currentUser: UserProfile = UserProfile(),
    val searchQuery: String = "",
    val selectedCategoryFilter: FoodCategory? = null,
    val availabilityFilter: AvailabilityFilter = AvailabilityFilter.ALL,
    val minCompatibilityFilter: Int = 0,
    val allBuddies: List<StudentProfile> = MockRepository.sampleStudents,
    val blockedBuddyIds: Set<String> = emptySet(),
    val reportedBuddyIds: Set<String> = emptySet(),
    val myBites: List<BitePost> = MockRepository.initialBites,
    val biteDraft: BiteDraft = BiteDraft(),
    val isSearchingMatches: Boolean = false,
    val matchingCandidates: List<StudentProfile> = emptyList(),
    val currentMatchIndex: Int = 0,
    val confirmedMatch: Pair<BitePost, StudentProfile>? = null,
    val chatMessagesByBiteId: Map<String, List<ChatMessage>> = MockRepository.initialChats,
    val snackbarMessage: String? = null
) {
    val filteredBuddies: List<StudentProfile>
        get() = allBuddies.filter { buddy ->
            if (buddy.id in blockedBuddyIds) return@filter false
            val matchesSearch = searchQuery.isBlank() ||
                buddy.firstName.contains(searchQuery, ignoreCase = true) ||
                buddy.branch.contains(searchQuery, ignoreCase = true) ||
                buddy.cravings.any { it.displayName.contains(searchQuery, ignoreCase = true) }
            val matchesCategory = selectedCategoryFilter == null || selectedCategoryFilter in buddy.cravings
            val matchesAvailability = when (availabilityFilter) {
                AvailabilityFilter.ALL -> true
                AvailabilityFilter.NOW -> buddy.isAvailableNow
                AvailabilityFilter.LATER -> !buddy.isAvailableNow
            }
            val matchesScore = buddy.matchCompatibility >= minCompatibilityFilter
            matchesSearch && matchesCategory && matchesAvailability && matchesScore
        }

    val currentCandidate: StudentProfile?
        get() = matchingCandidates.getOrNull(currentMatchIndex)
}

class BiteBuddyViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BiteBuddyUiState())
    val uiState: StateFlow<BiteBuddyUiState> = _uiState.asStateFlow()

    fun completeOnboarding(
        firstName: String,
        branch: String,
        year: String,
        college: String,
        selectedFoods: List<FoodCategory>
    ) {
        val cleanName = firstName.trim().ifBlank { "Aryan" }
        val foods = selectedFoods.ifEmpty { listOf(FoodCategory.MOMOS, FoodCategory.PIZZA) }
        _uiState.update { state ->
            state.copy(
                isOnboardingComplete = true,
                currentUser = state.currentUser.copy(
                    firstName = cleanName,
                    branch = branch,
                    year = year,
                    college = college,
                    isVerified = true,
                    favoriteFoods = foods
                ),
                biteDraft = state.biteDraft.copy(selectedFood = foods.first())
            )
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectCategoryFilter(category: FoodCategory?) {
        _uiState.update { state ->
            val next = if (state.selectedCategoryFilter == category) null else category
            state.copy(selectedCategoryFilter = next)
        }
    }

    fun selectAvailabilityFilter(filter: AvailabilityFilter) {
        _uiState.update { it.copy(availabilityFilter = filter) }
    }

    fun updateMinCompatibility(minScore: Int) {
        _uiState.update { it.copy(minCompatibilityFilter = minScore) }
    }

    fun resetFilters() {
        _uiState.update {
            it.copy(
                searchQuery = "",
                selectedCategoryFilter = null,
                availabilityFilter = AvailabilityFilter.ALL,
                minCompatibilityFilter = 0
            )
        }
    }

    fun updateBiteDraft(transform: (BiteDraft) -> BiteDraft) {
        _uiState.update { it.copy(biteDraft = transform(it.biteDraft)) }
    }

    fun startMatchingForDraft() {
        val draft = _uiState.value.biteDraft
        val blocked = _uiState.value.blockedBuddyIds
        _uiState.update {
            it.copy(
                isSearchingMatches = true,
                matchingCandidates = emptyList(),
                currentMatchIndex = 0
            )
        }
        viewModelScope.launch {
            delay(1600)
            val candidates = MockRepository.computeCompatibleMatches(
                food = draft.selectedFood,
                availableNow = draft.availableNow,
                preferredTime = draft.preferredTime,
                blockedIds = blocked
            )
            _uiState.update {
                it.copy(
                    isSearchingMatches = false,
                    matchingCandidates = candidates,
                    currentMatchIndex = 0
                )
            }
        }
    }

    fun quickInviteBuddy(buddy: StudentProfile) {
        val primaryFood = buddy.cravings.firstOrNull() ?: FoodCategory.MOMOS
        val location = MockRepository.approvedLocations.find { it.name == buddy.favoriteSpot }
            ?: MockRepository.approvedLocations.first()
        val timeText = if (buddy.isAvailableNow) "Right Now" else buddy.availability
        val newBite = BitePost(
            id = "bite_${UUID.randomUUID().toString().take(8)}",
            food = primaryFood,
            availableNow = buddy.isAvailableNow,
            preferredTime = timeText,
            location = location,
            note = "Quick invite for ${primaryFood.displayName}!",
            status = BiteStatus.UPCOMING,
            matchedBuddy = buddy,
            createdAt = "Just now"
        )
        createInitialChatForBite(newBite, buddy)
        _uiState.update { state ->
            state.copy(
                myBites = listOf(newBite) + state.myBites,
                confirmedMatch = newBite to buddy
            )
        }
    }

    fun acceptCurrentMatch() {
        val state = _uiState.value
        val buddy = state.currentCandidate ?: return
        val draft = state.biteDraft
        val location = MockRepository.approvedLocations.find { it.id == draft.selectedLocationId }
            ?: MockRepository.approvedLocations.first()
        val timeText = if (draft.availableNow) "Right Now" else draft.preferredTime

        val newBite = BitePost(
            id = "bite_${UUID.randomUUID().toString().take(8)}",
            food = draft.selectedFood,
            availableNow = draft.availableNow,
            preferredTime = timeText,
            location = location,
            note = draft.optionalMessage.ifBlank {
                "Craving ${draft.selectedFood.displayName} at ${location.name}"
            },
            status = BiteStatus.UPCOMING,
            matchedBuddy = buddy,
            createdAt = "Just now"
        )
        createInitialChatForBite(newBite, buddy)
        _uiState.update {
            it.copy(
                myBites = listOf(newBite) + it.myBites,
                confirmedMatch = newBite to buddy
            )
        }
    }

    fun declineCurrentMatch() {
        _uiState.update { state ->
            state.copy(currentMatchIndex = state.currentMatchIndex + 1)
        }
    }

    fun postBiteToCampusBoard() {
        val state = _uiState.value
        val draft = state.biteDraft
        val location = MockRepository.approvedLocations.find { it.id == draft.selectedLocationId }
            ?: MockRepository.approvedLocations.first()
        val timeText = if (draft.availableNow) "Right Now" else draft.preferredTime
        val activeBite = BitePost(
            id = "bite_${UUID.randomUUID().toString().take(8)}",
            food = draft.selectedFood,
            availableNow = draft.availableNow,
            preferredTime = timeText,
            location = location,
            note = draft.optionalMessage.ifBlank {
                "Open invite for ${draft.selectedFood.displayName}!"
            },
            status = BiteStatus.ACTIVE,
            matchedBuddy = null,
            createdAt = "Just now"
        )
        _uiState.update {
            it.copy(
                myBites = listOf(activeBite) + it.myBites,
                snackbarMessage = "Posted to PIET campus board! Buddies can now join."
            )
        }
    }

    private fun createInitialChatForBite(bite: BitePost, buddy: StudentProfile) {
        val initialMessages = listOf(
            ChatMessage(
                id = "sys_${bite.id}",
                senderIsMe = false,
                text = "Safety Reminder: Meet only at ${bite.location.name} (approved PIET public spot). Personal contact details are never exposed.",
                timestamp = "Now",
                isSystemReminder = true
            ),
            ChatMessage(
                id = "hi_${bite.id}",
                senderIsMe = false,
                text = "Hey! I am ${buddy.firstName} (${buddy.branch}, ${buddy.year}). Down for ${bite.food.displayName} at ${bite.location.name}.",
                timestamp = "Now"
            )
        )
        _uiState.update { state ->
            state.copy(
                chatMessagesByBiteId = state.chatMessagesByBiteId + (bite.id to initialMessages)
            )
        }
    }

    fun sendChatMessage(biteId: String, text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return
        val myMsg = ChatMessage(
            id = "msg_${UUID.randomUUID().toString().take(8)}",
            senderIsMe = true,
            text = trimmed,
            timestamp = "Now"
        )
        _uiState.update { state ->
            val currentList = state.chatMessagesByBiteId[biteId].orEmpty()
            state.copy(
                chatMessagesByBiteId = state.chatMessagesByBiteId + (biteId to (currentList + myMsg))
            )
        }

        // Simulate realistic buddy reply
        viewModelScope.launch {
            delay(900)
            val bite = _uiState.value.myBites.find { it.id == biteId }
            val replyText = when {
                trimmed.contains("late", ignoreCase = true) ->
                    "No worries at all! I'll grab a spot near ${bite?.location?.name ?: "the entrance"}."
                trimmed.contains("table", ignoreCase = true) ->
                    "Yes! Grabbing a table in the shaded seating area right now."
                trimmed.contains("order", ignoreCase = true) ->
                    "Definitely ${bite?.food?.popularDish ?: "the classic special"}! See you in a bit."
                else ->
                    "Sounds good! Heading to ${bite?.location?.name ?: "the meetup spot"} now."
            }
            val buddyMsg = ChatMessage(
                id = "reply_${UUID.randomUUID().toString().take(8)}",
                senderIsMe = false,
                text = replyText,
                timestamp = "Now"
            )
            _uiState.update { state ->
                val currentList = state.chatMessagesByBiteId[biteId].orEmpty()
                state.copy(
                    chatMessagesByBiteId = state.chatMessagesByBiteId + (biteId to (currentList + buddyMsg))
                )
            }
        }
    }

    fun completeBite(biteId: String, rating: Int, note: String) {
        _uiState.update { state ->
            val updated = state.myBites.map { bite ->
                if (bite.id == biteId) {
                    bite.copy(
                        status = BiteStatus.COMPLETED,
                        experienceRating = rating,
                        experienceNote = note.ifBlank { "Great campus food meetup!" }
                    )
                } else bite
            }
            state.copy(
                myBites = updated,
                snackbarMessage = "Bite marked completed! Thanks for sharing feedback."
            )
        }
    }

    fun updateProfile(
        firstName: String,
        branch: String,
        year: String,
        bio: String,
        foods: List<FoodCategory>
    ) {
        _uiState.update { state ->
            state.copy(
                currentUser = state.currentUser.copy(
                    firstName = firstName.trim().ifBlank { state.currentUser.firstName },
                    branch = branch,
                    year = year,
                    bio = bio.trim().ifBlank { state.currentUser.bio },
                    favoriteFoods = foods.ifEmpty { state.currentUser.favoriteFoods }
                ),
                snackbarMessage = "Profile updated!"
            )
        }
    }

    fun updatePrivacySettings(transform: (PrivacySettings) -> PrivacySettings) {
        _uiState.update { state ->
            state.copy(
                currentUser = state.currentUser.copy(
                    privacySettings = transform(state.currentUser.privacySettings)
                )
            )
        }
    }

    fun blockBuddy(buddyId: String, buddyName: String) {
        _uiState.update { state ->
            state.copy(
                blockedBuddyIds = state.blockedBuddyIds + buddyId,
                snackbarMessage = "$buddyName has been blocked and hidden from your campus feed."
            )
        }
    }

    fun unblockBuddy(buddyId: String) {
        _uiState.update { state ->
            state.copy(
                blockedBuddyIds = state.blockedBuddyIds - buddyId,
                snackbarMessage = "User unblocked."
            )
        }
    }

    fun reportBuddy(buddyId: String, buddyName: String, reason: String) {
        _uiState.update { state ->
            state.copy(
                reportedBuddyIds = state.reportedBuddyIds + buddyId,
                blockedBuddyIds = state.blockedBuddyIds + buddyId,
                snackbarMessage = "Reported $buddyName ($reason). Campus safety team notified."
            )
        }
    }

    fun consumeSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
