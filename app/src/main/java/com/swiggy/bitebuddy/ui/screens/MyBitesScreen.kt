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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.model.BitePost
import com.swiggy.bitebuddy.model.BiteStatus
import com.swiggy.bitebuddy.ui.theme.AmberGold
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
fun MyBitesScreen(
    uiState: BiteBuddyUiState,
    onOpenChat: (String) -> Unit,
    onCompleteBite: (String, Int, String) -> Unit,
    onPostBiteClick: () -> Unit
) {
    val activeBites = uiState.myBites.filter { it.status == BiteStatus.ACTIVE }
    val upcomingBites = uiState.myBites.filter { it.status == BiteStatus.UPCOMING }
    val completedBites = uiState.myBites.filter { it.status == BiteStatus.COMPLETED }

    var biteToRate by remember { mutableStateOf<BitePost?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column {
                Text(
                    text = "ACTIVITY LOG",
                    style = MaterialTheme.typography.labelSmall,
                    color = SwiggyOrangeDark,
                    letterSpacing = 0.8.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "My Bites",
                    style = MaterialTheme.typography.headlineLarge,
                    color = DeepNavy
                )
                Text(
                    text = "Active posts, upcoming meetups and past food experiences",
                    style = MaterialTheme.typography.bodyLarge,
                    color = DeepNavyMuted
                )
            }
        }

        item {
            BiteSectionTitle("Active Bites (${activeBites.size})")
        }
        if (activeBites.isEmpty()) {
            item {
                EmptySectionCard(
                    message = "No open bite posts right now.",
                    actionLabel = "Post a Bite",
                    onAction = onPostBiteClick
                )
            }
        } else {
            items(activeBites, key = { it.id }) { bite ->
                BiteCard(
                    bite = bite,
                    badgeText = "Waiting for Buddy",
                    badgeBg = SwiggyOrangeSoft,
                    badgeColor = SwiggyOrangeDark,
                    onOpenChat = null,
                    onMarkComplete = null
                )
            }
        }

        item {
            BiteSectionTitle("Upcoming Meetups (${upcomingBites.size})")
        }
        if (upcomingBites.isEmpty()) {
            item {
                EmptySectionCard(
                    message = "No upcoming meetups scheduled yet.",
                    actionLabel = "Find a Buddy",
                    onAction = onPostBiteClick
                )
            }
        } else {
            items(upcomingBites, key = { it.id }) { bite ->
                BiteCard(
                    bite = bite,
                    badgeText = "Confirmed",
                    badgeBg = MintGreenSoft,
                    badgeColor = MintGreen,
                    onOpenChat = { onOpenChat(bite.id) },
                    onMarkComplete = { biteToRate = bite }
                )
            }
        }

        item {
            BiteSectionTitle("Completed Bites & Previous Experiences (${completedBites.size})")
        }
        items(completedBites, key = { it.id }) { bite ->
            BiteCard(
                bite = bite,
                badgeText = "Completed",
                badgeBg = MintGreenSoft,
                badgeColor = MintGreen,
                onOpenChat = null,
                onMarkComplete = null
            )
        }
    }

    biteToRate?.let { bite ->
        var rating by remember { mutableIntStateOf(5) }
        var reviewNote by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { biteToRate = null },
            title = { Text("How was your bite with ${bite.matchedBuddy?.firstName ?: "your buddy"}?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        (1..5).forEach { star ->
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = "$star stars",
                                tint = if (star <= rating) AmberGold else WarmBorder,
                                modifier = Modifier
                                    .size(32.dp)
                                    .clickable { rating = star }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = reviewNote,
                        onValueChange = { reviewNote = it },
                        label = { Text("Share your experience (optional)") },
                        placeholder = { Text("Great company and awesome momos") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onCompleteBite(bite.id, rating, reviewNote)
                        biteToRate = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MintGreen)
                ) {
                    Text("Save Experience")
                }
            },
            dismissButton = {
                TextButton(onClick = { biteToRate = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun BiteSectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineMedium,
        color = DeepNavy
    )
}

@Composable
private fun EmptySectionCard(
    message: String,
    actionLabel: String,
    onAction: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = PureWhite,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, WarmBorder)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = DeepNavyMuted,
                modifier = Modifier.weight(1f)
            )
            TextButton(onClick = onAction) {
                Text(actionLabel, color = SwiggyOrange, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun BiteCard(
    bite: BitePost,
    badgeText: String,
    badgeBg: Color,
    badgeColor: Color,
    onOpenChat: (() -> Unit)?,
    onMarkComplete: (() -> Unit)?
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = PureWhite,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, WarmBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(bite.food.softBgColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = bite.food.icon,
                        contentDescription = bite.food.displayName,
                        tint = bite.food.accentColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (bite.matchedBuddy != null)
                            "${bite.food.displayName} with ${bite.matchedBuddy.firstName}"
                        else
                            "${bite.food.displayName} · Open Invite",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepNavy
                    )
                    Text(
                        text = bite.matchedBuddy?.let { "${it.branch} · ${it.year}" } ?: bite.createdAt,
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepNavyMuted
                    )
                }
                Surface(color = badgeBg, shape = RoundedCornerShape(50)) {
                    Text(
                        text = badgeText,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = badgeColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Rounded.Schedule, contentDescription = null, tint = SwiggyOrange, modifier = Modifier.size(15.dp))
                    Text(bite.preferredTime, style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = MintGreen, modifier = Modifier.size(15.dp))
                    Text(bite.location.name, style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                }
            }

            if (bite.note.isNotBlank()) {
                Text(
                    text = bite.note,
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeepNavyMuted
                )
            }

            if (bite.status == BiteStatus.COMPLETED && bite.experienceRating != null) {
                Surface(
                    color = WarmCream,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            repeat(bite.experienceRating) {
                                Icon(Icons.Rounded.Star, contentDescription = null, tint = AmberGold, modifier = Modifier.size(15.dp))
                            }
                            Text(
                                text = "· Experience Log",
                                style = MaterialTheme.typography.labelSmall,
                                color = DeepNavyMuted
                            )
                        }
                        if (!bite.experienceNote.isNullOrBlank()) {
                            Text(
                                text = "\"${bite.experienceNote}\"",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepNavy
                            )
                        }
                    }
                }
            }

            if (onOpenChat != null || onMarkComplete != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (onOpenChat != null) {
                        Button(
                            onClick = onOpenChat,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange)
                        ) {
                            Icon(Icons.Rounded.ChatBubble, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.size(6.dp))
                            Text("Open Chat")
                        }
                    }
                    if (onMarkComplete != null) {
                        OutlinedButton(
                            onClick = onMarkComplete,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MintGreen)
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MintGreen, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.size(6.dp))
                            Text("Complete", color = MintGreen)
                        }
                    }
                }
            }
        }
    }
}
