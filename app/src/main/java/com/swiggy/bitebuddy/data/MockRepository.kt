package com.swiggy.bitebuddy.data

import com.swiggy.bitebuddy.model.BitePost
import com.swiggy.bitebuddy.model.BiteStatus
import com.swiggy.bitebuddy.model.CampusLocation
import com.swiggy.bitebuddy.model.ChatMessage
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.model.StudentProfile

object MockRepository {

    val pilotCampuses = listOf(
        "PIET (Panipat Institute of Engineering & Technology)",
        "DTU (Coming Soon)",
        "NSUT (Coming Soon)",
        "VIT Vellore (Coming Soon)"
    )

    val approvedLocations = listOf(
        CampusLocation(
            id = "loc_canteen",
            name = "PIET Central Canteen",
            area = "Main Academic Lawn",
            seatingCapacity = "60+ tables · CCTV covered"
        ),
        CampusLocation(
            id = "loc_nescafe",
            name = "Nescafe Kiosk Courtyard",
            area = "Near Block A",
            seatingCapacity = "Open-air benches · High footfall"
        ),
        CampusLocation(
            id = "loc_library",
            name = "Central Library Plaza",
            area = "Library Steps",
            seatingCapacity = "Shaded seating · Public zone"
        ),
        CampusLocation(
            id = "loc_maingate",
            name = "Main Gate Food Plaza",
            area = "Campus Entrance",
            seatingCapacity = "Verified vendor zone"
        ),
        CampusLocation(
            id = "loc_blockb",
            name = "Academic Block B Atrium",
            area = "Ground Floor Lounge",
            seatingCapacity = "Student common area"
        ),
        CampusLocation(
            id = "loc_sports",
            name = "Sports Complex Juice Corner",
            area = "Beside Basketball Court",
            seatingCapacity = "Evening hangout spot"
        )
    )

    val sampleStudents = listOf(
        StudentProfile(
            id = "stu_aarav",
            firstName = "Aarav",
            branch = "CSE",
            year = "3rd Year",
            avatarColorHex = 0xFFFC8019,
            initials = "AA",
            bio = "Post-lab tandoori momos enthusiast. Always down for a 20-minute bite.",
            cravings = listOf(FoodCategory.MOMOS, FoodCategory.CHINESE, FoodCategory.BURGERS),
            availability = "Available Now",
            isAvailableNow = true,
            matchCompatibility = 96,
            favoriteSpot = "PIET Central Canteen",
            foodBadge = "Momo Regular"
        ),
        StudentProfile(
            id = "stu_diya",
            firstName = "Diya",
            branch = "IT",
            year = "2nd Year",
            avatarColorHex = 0xFF159B75,
            initials = "DY",
            bio = "Craving thin-crust pizza or grilled sandwiches between afternoon lectures.",
            cravings = listOf(FoodCategory.PIZZA, FoodCategory.SANDWICHES, FoodCategory.MOMOS),
            availability = "5:00 PM Today",
            isAvailableNow = false,
            matchCompatibility = 92,
            favoriteSpot = "Nescafe Kiosk Courtyard",
            foodBadge = "Thin-Crust Fan"
        ),
        StudentProfile(
            id = "stu_rohan",
            firstName = "Rohan",
            branch = "ECE",
            year = "4th Year",
            avatarColorHex = 0xFF14213D,
            initials = "RH",
            bio = "Biryani hunter and filter coffee regular. Placement prep needs good fuel.",
            cravings = listOf(FoodCategory.BIRYANI, FoodCategory.SOUTH_INDIAN, FoodCategory.CHINESE),
            availability = "Available Now",
            isAvailableNow = true,
            matchCompatibility = 89,
            favoriteSpot = "Main Gate Food Plaza",
            foodBadge = "Spice Explorer"
        ),
        StudentProfile(
            id = "stu_ananya",
            firstName = "Ananya",
            branch = "AI & DS",
            year = "2nd Year",
            avatarColorHex = 0xFFE0523C,
            initials = "AN",
            bio = "Looking for a laid-back buddy for evening momos or chilli paneer.",
            cravings = listOf(FoodCategory.MOMOS, FoodCategory.CHINESE, FoodCategory.SOUTH_INDIAN),
            availability = "5:00 PM Today",
            isAvailableNow = false,
            matchCompatibility = 94,
            favoriteSpot = "PIET Central Canteen",
            foodBadge = "Evening Regular"
        ),
        StudentProfile(
            id = "stu_kabir",
            firstName = "Kabir",
            branch = "ME",
            year = "3rd Year",
            avatarColorHex = 0xFFD97706,
            initials = "KB",
            bio = "Post-workshop burger cravings hit different. Quick 30-minute meetup.",
            cravings = listOf(FoodCategory.BURGERS, FoodCategory.PIZZA, FoodCategory.SANDWICHES),
            availability = "Available Now",
            isAvailableNow = true,
            matchCompatibility = 85,
            favoriteSpot = "Sports Complex Juice Corner",
            foodBadge = "Burger Buff"
        ),
        StudentProfile(
            id = "stu_meera",
            firstName = "Meera",
            branch = "CSE",
            year = "1st Year",
            avatarColorHex = 0xFF0D9488,
            initials = "MR",
            bio = "New to PIET. Would love company for masala dosa or grilled sandwiches.",
            cravings = listOf(FoodCategory.SOUTH_INDIAN, FoodCategory.SANDWICHES, FoodCategory.MOMOS),
            availability = "6:30 PM Today",
            isAvailableNow = false,
            matchCompatibility = 88,
            favoriteSpot = "Central Library Plaza",
            foodBadge = "Dosa Regular"
        ),
        StudentProfile(
            id = "stu_vihaan",
            firstName = "Vihaan",
            branch = "Civil",
            year = "3rd Year",
            avatarColorHex = 0xFF14213D,
            initials = "VH",
            bio = "After basketball practice, biryani or loaded burgers are mandatory.",
            cravings = listOf(FoodCategory.BIRYANI, FoodCategory.BURGERS, FoodCategory.CHINESE),
            availability = "6:30 PM Today",
            isAvailableNow = false,
            matchCompatibility = 82,
            favoriteSpot = "Sports Complex Juice Corner",
            foodBadge = "Post-Game Eater"
        ),
        StudentProfile(
            id = "stu_ishita",
            firstName = "Ishita",
            branch = "MBA",
            year = "1st Year",
            avatarColorHex = 0xFFFC8019,
            initials = "IS",
            bio = "Case study break means grilled sandwiches and cold coffee at Nescafe.",
            cravings = listOf(FoodCategory.SANDWICHES, FoodCategory.PIZZA, FoodCategory.MOMOS),
            availability = "Available Now",
            isAvailableNow = true,
            matchCompatibility = 91,
            favoriteSpot = "Nescafe Kiosk Courtyard",
            foodBadge = "Cafe Regular"
        )
    )

    val popularCravings = listOf(
        "Steamed Momos · 18 craving",
        "Peri-Peri Burgers · 12 craving",
        "Masala Dosa · 9 craving",
        "Thin-Crust Pizza · 14 craving"
    )

    val initialBites = listOf(
        BitePost(
            id = "bite_upcoming_1",
            food = FoodCategory.PIZZA,
            availableNow = false,
            preferredTime = "5:00 PM Today",
            location = approvedLocations[1],
            note = "Splitting a medium thin-crust after DBMS lecture.",
            status = BiteStatus.UPCOMING,
            matchedBuddy = sampleStudents[1],
            createdAt = "1 hr ago"
        ),
        BitePost(
            id = "bite_completed_1",
            food = FoodCategory.MOMOS,
            availableNow = false,
            preferredTime = "Yesterday, 5:15 PM",
            location = approvedLocations[0],
            note = "Kurkure momos and mint chutney at Central Canteen.",
            status = BiteStatus.COMPLETED,
            matchedBuddy = sampleStudents[0],
            createdAt = "Yesterday",
            experienceRating = 5,
            experienceNote = "Great conversation about hackathons and awesome momos."
        ),
        BitePost(
            id = "bite_completed_2",
            food = FoodCategory.SOUTH_INDIAN,
            availableNow = false,
            preferredTime = "Mon, 1:15 PM",
            location = approvedLocations[3],
            note = "Quick Mysore masala dosa lunch break.",
            status = BiteStatus.COMPLETED,
            matchedBuddy = sampleStudents[2],
            createdAt = "3 days ago",
            experienceRating = 5,
            experienceNote = "Easygoing lunch meetup, right on time."
        )
    )

    val initialChats: Map<String, List<ChatMessage>> = mapOf(
        "bite_upcoming_1" to listOf(
            ChatMessage(
                id = "sys_1",
                senderIsMe = false,
                text = "Safety Reminder: Meet only at PIET's approved public spots. Never share personal phone numbers or hostel room details.",
                timestamp = "4:02 PM",
                isSystemReminder = true
            ),
            ChatMessage(
                id = "msg_1",
                senderIsMe = false,
                text = "Hey! Excited for pizza at 5:00 PM near Nescafe Kiosk Courtyard.",
                timestamp = "4:03 PM"
            ),
            ChatMessage(
                id = "msg_2",
                senderIsMe = true,
                text = "Same here. My lab wraps up at 4:50, I will head straight there.",
                timestamp = "4:05 PM"
            )
        )
    )

    val conversationStarters = listOf(
        "Still on for this meetup?",
        "I am near the main entrance of the spot.",
        "Should we grab a table first?",
        "Running 5 mins late, see you soon.",
        "What is your go-to order here?"
    )

    fun computeCompatibleMatches(
        food: FoodCategory,
        availableNow: Boolean,
        preferredTime: String,
        blockedIds: Set<String>
    ): List<StudentProfile> {
        return sampleStudents
            .filter { it.id !in blockedIds }
            .map { student ->
                var score = 55
                if (food in student.cravings) score += 28
                if (student.cravings.firstOrNull() == food) score += 7
                if (availableNow && student.isAvailableNow) score += 8
                else if (!availableNow && student.availability.contains(preferredTime.substringBefore(" "), ignoreCase = true)) score += 8
                else if (!availableNow && !student.isAvailableNow) score += 4
                student.copy(matchCompatibility = score.coerceAtMost(99))
            }
            .sortedByDescending { it.matchCompatibility }
    }
}
