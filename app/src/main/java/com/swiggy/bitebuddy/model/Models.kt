package com.swiggy.bitebuddy.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BakeryDining
import androidx.compose.material.icons.rounded.BreakfastDining
import androidx.compose.material.icons.rounded.LocalPizza
import androidx.compose.material.icons.rounded.LunchDining
import androidx.compose.material.icons.rounded.RamenDining
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.RiceBowl
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class FoodCategory(
    val displayName: String,
    val icon: ImageVector,
    val tagline: String,
    val accentColor: Color,
    val softBgColor: Color,
    val popularDish: String
) {
    MOMOS(
        displayName = "Momos",
        icon = Icons.Rounded.BakeryDining,
        tagline = "Steamed & tandoori",
        accentColor = Color(0xFFFC8019),
        softBgColor = Color(0xFFFFF0E2),
        popularDish = "Kurkure Veg Momos"
    ),
    PIZZA(
        displayName = "Pizza",
        icon = Icons.Rounded.LocalPizza,
        tagline = "Thin crust & wood-fired",
        accentColor = Color(0xFFE0523C),
        softBgColor = Color(0xFFFEECE9),
        popularDish = "Farmhouse Thin Crust"
    ),
    BURGERS(
        displayName = "Burgers",
        icon = Icons.Rounded.LunchDining,
        tagline = "Crispy & double-stacked",
        accentColor = Color(0xFFD97706),
        softBgColor = Color(0xFFFEF3C7),
        popularDish = "Peri-Peri Crunch Burger"
    ),
    SANDWICHES(
        displayName = "Sandwiches",
        icon = Icons.Rounded.BreakfastDining,
        tagline = "Grilled & toasted",
        accentColor = Color(0xFF159B75),
        softBgColor = Color(0xFFE6F6F0),
        popularDish = "Bombay Masala Grill"
    ),
    BIRYANI(
        displayName = "Biryani",
        icon = Icons.Rounded.RiceBowl,
        tagline = "Slow-cooked & spiced",
        accentColor = Color(0xFFB45309),
        softBgColor = Color(0xFFFEF0DC),
        popularDish = "Hyderabadi Dum Biryani"
    ),
    CHINESE(
        displayName = "Chinese",
        icon = Icons.Rounded.RamenDining,
        tagline = "Wok-tossed bowls",
        accentColor = Color(0xFF14213D),
        softBgColor = Color(0xFFEDF0F7),
        popularDish = "Chilli Paneer & Noodles"
    ),
    SOUTH_INDIAN(
        displayName = "South Indian",
        icon = Icons.Rounded.Restaurant,
        tagline = "Crisp dosa & filter coffee",
        accentColor = Color(0xFF0D9488),
        softBgColor = Color(0xFFE6F7F5),
        popularDish = "Mysore Masala Dosa"
    )
}

data class CampusLocation(
    val id: String,
    val name: String,
    val area: String,
    val campus: String = "PIET",
    val isWellLitPublicSpot: Boolean = true,
    val seatingCapacity: String = "Open seating"
)

data class StudentProfile(
    val id: String,
    val firstName: String,
    val branch: String,
    val year: String,
    val campus: String = "PIET",
    val avatarColorHex: Long,
    val initials: String,
    val bio: String,
    val cravings: List<FoodCategory>,
    val availability: String,
    val isAvailableNow: Boolean,
    val matchCompatibility: Int,
    val isVerified: Boolean = true,
    val favoriteSpot: String,
    val foodBadge: String
)

enum class BiteStatus {
    ACTIVE,
    UPCOMING,
    COMPLETED
}

data class BitePost(
    val id: String,
    val food: FoodCategory,
    val availableNow: Boolean,
    val preferredTime: String,
    val location: CampusLocation,
    val note: String,
    val status: BiteStatus,
    val matchedBuddy: StudentProfile? = null,
    val createdAt: String = "Just now",
    val experienceRating: Int? = null,
    val experienceNote: String? = null
)

data class ChatMessage(
    val id: String,
    val senderIsMe: Boolean,
    val text: String,
    val timestamp: String,
    val isSystemReminder: Boolean = false
)

data class PrivacySettings(
    val campusOnlyDiscovery: Boolean = true,
    val hideLastName: Boolean = true,
    val autoExpireChat: Boolean = true,
    val showAvailabilityStatus: Boolean = true
)

data class UserProfile(
    val firstName: String = "Aryan",
    val branch: String = "CSE",
    val year: String = "3rd Year",
    val college: String = "PIET",
    val isVerified: Boolean = true,
    val favoriteFoods: List<FoodCategory> = listOf(FoodCategory.MOMOS, FoodCategory.PIZZA, FoodCategory.CHINESE),
    val bio: String = "Always up for evening momos or a quick masala dosa break between labs.",
    val privacySettings: PrivacySettings = PrivacySettings()
)

enum class AvailabilityFilter(val label: String) {
    ALL("All"),
    NOW("Available Now"),
    LATER("Later Today")
}

data class BiteDraft(
    val selectedFood: FoodCategory = FoodCategory.MOMOS,
    val availableNow: Boolean = true,
    val preferredTime: String = "5:00 PM",
    val selectedLocationId: String = "loc_canteen",
    val optionalMessage: String = ""
)
