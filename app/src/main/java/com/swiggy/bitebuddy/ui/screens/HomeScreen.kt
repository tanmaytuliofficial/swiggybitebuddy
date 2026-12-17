package com.swiggy.bitebuddy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.AddCircle
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.data.MockRepository
import com.swiggy.bitebuddy.model.BitePost
import com.swiggy.bitebuddy.model.BiteStatus
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.model.StudentProfile
import com.swiggy.bitebuddy.ui.components.BrandHeaderBar
import com.swiggy.bitebuddy.ui.components.CompatibilityBadge
import com.swiggy.bitebuddy.ui.components.StudentAvatar
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.MintGreenSoft
import com.swiggy.bitebuddy.ui.theme.PureWhite
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeDark
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeSoft
import com.swiggy.bitebuddy.ui.theme.WarmBorder
import com.swiggy.bitebuddy.ui.theme.WarmCream
import com.swiggy.bitebuddy.viewmodel.BiteBuddyUiState

@Composable
fun HomeScreen(
    uiState: BiteBuddyUiState,
    onSearchClick: () -> Unit,
    onCategoryClick: (FoodCategory) -> Unit,
    onPostBiteClick: () -> Unit,
    onDiscoverAllClick: () -> Unit,
    onBuddyInviteClick: (StudentProfile) -> Unit,
    onOpenChatClick: (String) -> Unit,
    onMyBitesClick: () -> Unit,
    onSafetyClick: () -> Unit
) {
    val availableBuddies = uiState.allBuddies.filter {
        it.id !in uiState.blockedBuddyIds
    }
    val upcomingBites = uiState.myBites.filter { it.status == BiteStatus.UPCOMING }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        // Consistent Brand Header + Greeting
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(top = 18.dp)
            ) {
                BrandHeaderBar(
                    campus = uiState.currentUser.college,
                    rightAction = {
                        IconButton(
                            onClick = onSafetyClick,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(MintGreenSoft)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shield,
                                contentDescription = "Safety Center",
                                tint = MintGreen,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Hey, hungry human!",
                    style = MaterialTheme.typography.headlineLarge,
                    color = DeepNavy
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "What are we craving today?",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavyMuted,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.height(16.dp))

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable(onClick = onSearchClick),
                    color = PureWhite,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Search",
                            tint = SwiggyOrange
                        )
                        Text(
                            text = "Search food buddies, momos, pizza, CSE...",
                            style = MaterialTheme.typography.bodyLarge,
                            color = DeepNavyMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Quick Action: Post a Bite Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(DeepNavy, DeepNavy.copy(alpha = 0.93f))
                        )
                    )
                    .clickable(onClick = onPostBiteClick)
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "INSTANT CAMPUS MATCH",
                            style = MaterialTheme.typography.labelSmall,
                            color = SwiggyOrange,
                            letterSpacing = 0.8.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Friends busy? Find a bite buddy in 30 seconds",
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite
                        )
                        Text(
                            text = "Pick your craving and an approved PIET spot",
                            style = MaterialTheme.typography.bodyMedium,
                            color = PureWhite.copy(alpha = 0.76f)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Button(
                        onClick = onPostBiteClick,
                        colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AddCircle,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Post Bite", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }

        // Food Categories
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    eyebrow = "CRAVINGS",
                    title = "Food Categories",
                    actionText = "Explore all",
                    onActionClick = onDiscoverAllClick
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(FoodCategory.entries) { category ->
                        Surface(
                            modifier = Modifier
                                .width(124.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { onCategoryClick(category) },
                            color = PureWhite,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, WarmBorder)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                horizontalAlignment = Alignment.Start,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(category.softBgColor),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = category.icon,
                                        contentDescription = category.displayName,
                                        tint = category.accentColor,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                                Text(
                                    text = category.displayName,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepNavy,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = category.tagline,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DeepNavyMuted,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // Popular Cravings at PIET
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    eyebrow = "TRENDING ON CAMPUS",
                    title = "Popular Cravings at PIET",
                    actionText = null,
                    onActionClick = {}
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(MockRepository.popularCravings) { craving ->
                        Surface(
                            color = SwiggyOrangeSoft,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, SwiggyOrange.copy(alpha = 0.25f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.TrendingUp,
                                    contentDescription = null,
                                    tint = SwiggyOrangeDark,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = craving,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DeepNavy
                                )
                            }
                        }
                    }
                }
            }
        }

        // Available Campus Buddies
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    eyebrow = "VERIFIED STUDENTS",
                    title = "Available Campus Buddies",
                    actionText = "See all",
                    onActionClick = onDiscoverAllClick
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(availableBuddies.take(5), key = { it.id }) { buddy ->
                        HomeBuddyCard(
                            buddy = buddy,
                            onInviteClick = { onBuddyInviteClick(buddy) }
                        )
                    }
                }
            }
        }

        // Upcoming Bites
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    eyebrow = "YOUR SCHEDULE",
                    title = "Upcoming Bites",
                    actionText = "My Bites",
                    onActionClick = onMyBitesClick
                )
                if (upcomingBites.isEmpty()) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        color = PureWhite,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, WarmBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "No upcoming meetups yet",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepNavy
                                )
                                Text(
                                    text = "Post a bite to match with someone craving the same food.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DeepNavyMuted
                                )
                            }
                            IconButton(onClick = onPostBiteClick) {
                                Icon(
                                    Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Post Bite",
                                    tint = SwiggyOrange
                                )
                            }
                        }
                    }
                } else {
                    upcomingBites.take(2).forEach { bite ->
                        UpcomingBiteHomeCard(
                            bite = bite,
                            onOpenChat = { onOpenChatClick(bite.id) },
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(
    eyebrow: String,
    title: String,
    actionText: String?,
    onActionClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = eyebrow,
                style = MaterialTheme.typography.labelSmall,
                color = SwiggyOrangeDark,
                letterSpacing = 0.8.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = DeepNavy
            )
        }
        if (actionText != null) {
            Text(
                text = actionText,
                style = MaterialTheme.typography.labelLarge,
                color = SwiggyOrange,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onActionClick)
                    .padding(horizontal = 6.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun HomeBuddyCard(
    buddy: StudentProfile,
    onInviteClick: () -> Unit
) {
    Surface(
        modifier = Modifier.width(226.dp),
        color = PureWhite,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, WarmBorder)
    ) {
        Column(
            modifier = Modifier.padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StudentAvatar(student = buddy, size = 44.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = buddy.firstName,
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepNavy
                    )
                    Text(
                        text = "${buddy.branch} · ${buddy.year}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepNavyMuted
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CompatibilityBadge(score = buddy.matchCompatibility)
                Surface(
                    color = if (buddy.isAvailableNow) MintGreenSoft else SwiggyOrangeSoft,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = if (buddy.isAvailableNow) "Now" else buddy.availability.substringBefore(" "),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (buddy.isAvailableNow) MintGreen else SwiggyOrangeDark,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = "Craving: ${buddy.cravings.take(2).joinToString(" · ") { it.displayName }}",
                style = MaterialTheme.typography.bodyMedium,
                color = DeepNavy,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Button(
                onClick = onInviteClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                Text("Invite for Bite", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun UpcomingBiteHomeCard(
    bite: BitePost,
    onOpenChat: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onOpenChat),
        color = PureWhite,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, WarmBorder)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(bite.food.softBgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = bite.food.icon,
                    contentDescription = bite.food.displayName,
                    tint = bite.food.accentColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = "${bite.food.displayName} with ${bite.matchedBuddy?.firstName ?: "Campus Buddy"}",
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepNavy
                )
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Rounded.Schedule, contentDescription = null, tint = SwiggyOrange, modifier = Modifier.size(14.dp))
                    Text(bite.preferredTime, style = MaterialTheme.typography.bodyMedium, color = DeepNavyMuted)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = MintGreen, modifier = Modifier.size(14.dp))
                    Text(bite.location.name, style = MaterialTheme.typography.bodyMedium, color = DeepNavyMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            Surface(
                color = SwiggyOrangeSoft,
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "Chat",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelLarge,
                    color = SwiggyOrangeDark
                )
            }
        }
    }
}
