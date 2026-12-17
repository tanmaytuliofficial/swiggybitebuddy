package com.swiggy.bitebuddy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardIos
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.model.PrivacySettings
import com.swiggy.bitebuddy.ui.components.FoodCategoryChip
import com.swiggy.bitebuddy.ui.components.VerifiedCampusBadge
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    uiState: BiteBuddyUiState,
    onEditProfile: (String, String, String, String, List<FoodCategory>) -> Unit,
    onUpdatePrivacy: ((PrivacySettings) -> PrivacySettings) -> Unit,
    onOpenSafetyCenter: () -> Unit
) {
    val user = uiState.currentUser
    var showEditDialog by remember { mutableStateOf(false) }
    val userInitials = user.firstName.trim().take(2).uppercase().ifEmpty { "BB" }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "STUDENT ACCOUNT",
                        style = MaterialTheme.typography.labelSmall,
                        color = SwiggyOrangeDark,
                        letterSpacing = 0.8.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "My Profile",
                        style = MaterialTheme.typography.headlineLarge,
                        color = DeepNavy
                    )
                }
                TextButton(onClick = { showEditDialog = true }) {
                    Icon(Icons.Rounded.Edit, contentDescription = null, tint = SwiggyOrange, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.size(4.dp))
                    Text("Edit", color = SwiggyOrange, fontWeight = FontWeight.Bold)
                }
            }
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = PureWhite,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, WarmBorder)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(SwiggyOrangeSoft)
                                .border(1.5.dp, SwiggyOrange.copy(alpha = 0.6f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = userInitials,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = SwiggyOrangeDark
                            )
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = user.firstName,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DeepNavy
                                )
                                Icon(
                                    imageVector = Icons.Rounded.Verified,
                                    contentDescription = "Verified",
                                    tint = MintGreen,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = "${user.branch} · ${user.year}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = DeepNavyMuted
                            )
                            VerifiedCampusBadge(campus = user.college)
                        }
                    }

                    Text(
                        text = user.bio,
                        style = MaterialTheme.typography.bodyLarge,
                        color = DeepNavy
                    )
                }
            }
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = PureWhite,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, WarmBorder)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MintGreenSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.School, contentDescription = null, tint = MintGreen)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text("College & Verification", style = MaterialTheme.typography.titleMedium, color = DeepNavy)
                        Text(
                            "PIET (Panipat Institute of Engineering & Technology) · Verified Student ID",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepNavyMuted
                        )
                    }
                }
            }
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = PureWhite,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, WarmBorder)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Food Preferences", style = MaterialTheme.typography.titleMedium, color = DeepNavy)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        user.favoriteFoods.forEach { food ->
                            Surface(color = food.softBgColor, shape = RoundedCornerShape(50)) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = food.icon,
                                        contentDescription = null,
                                        tint = food.accentColor,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = food.displayName,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = DeepNavy
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = PureWhite,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, WarmBorder)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Settings & Privacy", style = MaterialTheme.typography.titleMedium, color = DeepNavy)

                    PrivacySwitchRow(
                        title = "PIET Campus-Only Discovery",
                        subtitle = "Only verified students from your campus see you",
                        checked = user.privacySettings.campusOnlyDiscovery,
                        onCheckedChange = { checked ->
                            onUpdatePrivacy { it.copy(campusOnlyDiscovery = checked) }
                        }
                    )
                    PrivacySwitchRow(
                        title = "Hide Last Name & Contact Info",
                        subtitle = "Phone number and email are never exposed",
                        checked = user.privacySettings.hideLastName,
                        onCheckedChange = { checked ->
                            onUpdatePrivacy { it.copy(hideLastName = checked) }
                        }
                    )
                    PrivacySwitchRow(
                        title = "Auto-Expire Temporary Chats",
                        subtitle = "Chats close automatically after meetup completion",
                        checked = user.privacySettings.autoExpireChat,
                        onCheckedChange = { checked ->
                            onUpdatePrivacy { it.copy(autoExpireChat = checked) }
                        }
                    )
                }
            }
        }

        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onOpenSafetyCenter),
                color = MintGreenSoft,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Rounded.Shield, contentDescription = null, tint = MintGreen, modifier = Modifier.size(26.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Campus Safety & Guidelines Center",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepNavy
                        )
                        Text(
                            text = "Approved PIET spots, verification, block list (${uiState.blockedBuddyIds.size})",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepNavyMuted
                        )
                    }
                    Icon(Icons.AutoMirrored.Rounded.ArrowForwardIos, contentDescription = null, tint = MintGreen, modifier = Modifier.size(16.dp))
                }
            }
        }
    }

    if (showEditDialog) {
        var nameInput by remember { mutableStateOf(user.firstName) }
        var branchInput by remember { mutableStateOf(user.branch) }
        var yearInput by remember { mutableStateOf(user.year) }
        var bioInput by remember { mutableStateOf(user.bio) }
        val foodsInput = remember { mutableStateListOf(*user.favoriteFoods.toTypedArray()) }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Profile") },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        label = { Text("First Name") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = branchInput,
                        onValueChange = { branchInput = it },
                        label = { Text("Branch") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = yearInput,
                        onValueChange = { yearInput = it },
                        label = { Text("Year") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = bioInput,
                        onValueChange = { bioInput = it },
                        label = { Text("Food Bio") },
                        maxLines = 3
                    )
                    Text("Favorite Cravings", style = MaterialTheme.typography.labelLarge)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        FoodCategory.entries.forEach { cat ->
                            val selected = cat in foodsInput
                            FoodCategoryChip(
                                category = cat,
                                selected = selected,
                                onClick = {
                                    if (selected && foodsInput.size > 1) foodsInput.remove(cat)
                                    else if (!selected) foodsInput.add(cat)
                                }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onEditProfile(nameInput, branchInput, yearInput, bioInput, foodsInput.toList())
                        showEditDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange)
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun PrivacySwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge, color = DeepNavy, fontWeight = FontWeight.SemiBold)
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = DeepNavyMuted)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = PureWhite,
                checkedTrackColor = MintGreen
            )
        )
    }
}
