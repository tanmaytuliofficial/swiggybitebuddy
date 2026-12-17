package com.swiggy.bitebuddy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.swiggy.bitebuddy.data.MockRepository
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.MintGreenSoft
import com.swiggy.bitebuddy.ui.theme.PureWhite
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.WarmBorder
import com.swiggy.bitebuddy.ui.theme.WarmCream
import com.swiggy.bitebuddy.viewmodel.BiteBuddyUiState

@Composable
fun SafetyCenterScreen(
    uiState: BiteBuddyUiState,
    onBack: () -> Unit,
    onUnblockBuddy: (String) -> Unit
) {
    val blockedBuddies = uiState.allBuddies.filter { it.id in uiState.blockedBuddyIds }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = DeepNavy)
            }
            Column {
                Text(
                    text = "Safety & Trust Center",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DeepNavy
                )
                Text(
                    text = "Built for safe, food-first campus meetups",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeepNavyMuted
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Surface(
                    color = MintGreenSoft,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Verified, contentDescription = null, tint = MintGreen, modifier = Modifier.size(28.dp))
                        Column {
                            Text("Student Verification Active", style = MaterialTheme.typography.titleMedium, color = DeepNavy)
                            Text(
                                "Verified ${uiState.currentUser.college} student (${uiState.currentUser.firstName}). Only verified students from your campus can discover you.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepNavyMuted
                            )
                        }
                    }
                }
            }

            item {
                Surface(
                    color = PureWhite,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, WarmBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.Lock, contentDescription = null, tint = SwiggyOrange)
                            Text("Zero Personal Contact Exposure", style = MaterialTheme.typography.titleMedium, color = DeepNavy)
                        }
                        SafetyBullet("Phone numbers, emails, and hostel rooms are never shown.")
                        SafetyBullet("Chats are temporary and tied only to your active food meetup.")
                        SafetyBullet("Meet strictly at approved, well-lit public campus locations.")
                    }
                }
            }

            item {
                Text(
                    text = "Approved PIET Public Meetup Spots",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavy
                )
            }
            items(MockRepository.approvedLocations) { spot ->
                Surface(
                    color = PureWhite,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, WarmBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = MintGreen)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(spot.name, style = MaterialTheme.typography.titleMedium, color = DeepNavy)
                            Text("${spot.area} · ${spot.seatingCapacity}", style = MaterialTheme.typography.bodyMedium, color = DeepNavyMuted)
                        }
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Approved", tint = MintGreen, modifier = Modifier.size(18.dp))
                    }
                }
            }

            item {
                Text(
                    text = "Blocked Users (${blockedBuddies.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavy
                )
            }
            if (blockedBuddies.isEmpty()) {
                item {
                    Surface(
                        color = PureWhite,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, WarmBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.Shield, contentDescription = null, tint = MintGreen)
                            Text(
                                "You have not blocked anyone. You can block or report any user from Discover or Chat.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepNavyMuted
                            )
                        }
                    }
                }
            } else {
                items(blockedBuddies, key = { it.id }) { buddy ->
                    Surface(
                        color = PureWhite,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, WarmBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.Block, contentDescription = null, tint = DeepNavyMuted)
                                Text("${buddy.firstName} (${buddy.branch})", style = MaterialTheme.typography.titleMedium, color = DeepNavy)
                            }
                            TextButton(onClick = { onUnblockBuddy(buddy.id) }) {
                                Text("Unblock", color = SwiggyOrange)
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.size(16.dp)) }
        }
    }
}

@Composable
private fun SafetyBullet(text: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MintGreen, modifier = Modifier.size(16.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
    }
}
