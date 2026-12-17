package com.swiggy.bitebuddy

import com.swiggy.bitebuddy.data.MockRepository
import com.swiggy.bitebuddy.model.AvailabilityFilter
import com.swiggy.bitebuddy.model.BiteStatus
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.viewmodel.BiteBuddyViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BiteBuddyViewModelTest {

    @Test
    fun onboardingUpdatesUserAndMarksComplete() {
        val vm = BiteBuddyViewModel()
        vm.completeOnboarding(
            firstName = "Kavya",
            branch = "CSE",
            year = "2nd Year",
            college = "PIET",
            selectedFoods = listOf(FoodCategory.MOMOS, FoodCategory.SOUTH_INDIAN)
        )
        val state = vm.uiState.value
        assertTrue(state.isOnboardingComplete)
        assertEquals("Kavya", state.currentUser.firstName)
        assertEquals("PIET", state.currentUser.college)
        assertTrue(state.currentUser.isVerified)
        assertEquals(2, state.currentUser.favoriteFoods.size)
    }

    @Test
    fun filtersExcludeNonMatchingBuddies() {
        val vm = BiteBuddyViewModel()
        vm.selectCategoryFilter(FoodCategory.BIRYANI)
        vm.selectAvailabilityFilter(AvailabilityFilter.NOW)
        val filtered = vm.uiState.value.filteredBuddies
        assertTrue(filtered.isNotEmpty())
        assertTrue(filtered.all { FoodCategory.BIRYANI in it.cravings && it.isAvailableNow })
    }

    @Test
    fun matchingRanksPreferredFoodHigher() {
        val matches = MockRepository.computeCompatibleMatches(
            food = FoodCategory.MOMOS,
            availableNow = true,
            preferredTime = "5:00 PM",
            blockedIds = emptySet()
        )
        assertTrue(matches.isNotEmpty())
        assertTrue(FoodCategory.MOMOS in matches.first().cravings)
        assertTrue(matches.first().matchCompatibility >= matches.last().matchCompatibility)
    }

    @Test
    fun quickInviteCreatesUpcomingBiteAndChat() {
        val vm = BiteBuddyViewModel()
        val buddy = MockRepository.sampleStudents.first()
        vm.quickInviteBuddy(buddy)

        val state = vm.uiState.value
        assertNotNull(state.confirmedMatch)
        val createdBite = state.confirmedMatch!!.first
        assertEquals(BiteStatus.UPCOMING, createdBite.status)
        val chat = state.chatMessagesByBiteId[createdBite.id]
        assertNotNull(chat)
        assertTrue(chat!!.any { it.isSystemReminder })
    }

    @Test
    fun blockingBuddyHidesThemFromDiscover() {
        val vm = BiteBuddyViewModel()
        val buddy = MockRepository.sampleStudents.first()
        vm.blockBuddy(buddy.id, buddy.firstName)
        val filtered = vm.uiState.value.filteredBuddies
        assertFalse(filtered.any { it.id == buddy.id })
    }
}
