package com.swiggy.bitebuddy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.data.MockRepository
import com.swiggy.bitebuddy.model.BiteDraft
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.ui.components.FoodCategoryChip
import com.swiggy.bitebuddy.ui.components.SafetyReminderBanner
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PostBiteScreen(
    draft: BiteDraft,
    onUpdateDraft: ((BiteDraft) -> BiteDraft) -> Unit,
    onFindBuddyClick: () -> Unit
) {
    val timeSlots = listOf("5:00 PM", "5:30 PM", "6:30 PM", "7:30 PM", "8:15 PM")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Column {
                Text(
                    text = "NEW BITE REQUEST",
                    style = MaterialTheme.typography.labelSmall,
                    color = SwiggyOrangeDark,
                    letterSpacing = 0.8.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Post a Bite",
                    style = MaterialTheme.typography.headlineLarge,
                    color = DeepNavy
                )
                Text(
                    text = "Share what you are craving and match with a PIET student.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = DeepNavyMuted
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "1. What are you craving?",
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepNavy
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FoodCategory.entries.forEach { category ->
                        FoodCategoryChip(
                            category = category,
                            selected = draft.selectedFood == category,
                            onClick = {
                                onUpdateDraft { it.copy(selectedFood = category) }
                            }
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "2. When do you want to eat?",
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepNavy
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AvailabilityToggleCard(
                        title = "Available Now",
                        subtitle = "Ready in 10-15 mins",
                        selected = draft.availableNow,
                        onClick = { onUpdateDraft { it.copy(availableNow = true) } },
                        modifier = Modifier.weight(1f)
                    )
                    AvailabilityToggleCard(
                        title = "Schedule Later",
                        subtitle = "Pick a time today",
                        selected = !draft.availableNow,
                        onClick = { onUpdateDraft { it.copy(availableNow = false) } },
                        modifier = Modifier.weight(1f)
                    )
                }

                if (!draft.availableNow) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        timeSlots.forEach { slot ->
                            val selected = draft.preferredTime == slot
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onUpdateDraft { it.copy(preferredTime = slot) } },
                                color = if (selected) DeepNavy else PureWhite,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, if (selected) DeepNavy else WarmBorder)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.Schedule,
                                        contentDescription = null,
                                        tint = if (selected) PureWhite else SwiggyOrange,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = slot,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) PureWhite else DeepNavy
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "3. Approved Public Meetup Spot",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepNavy
                    )
                    Icon(
                        imageVector = Icons.Rounded.VerifiedUser,
                        contentDescription = "Safe Spot",
                        tint = MintGreen,
                        modifier = Modifier.size(16.dp)
                    )
                }

                MockRepository.approvedLocations.forEach { spot ->
                    val isSelected = draft.selectedLocationId == spot.id
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onUpdateDraft { it.copy(selectedLocationId = spot.id) } },
                        color = if (isSelected) SwiggyOrangeSoft else PureWhite,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, if (isSelected) SwiggyOrange else WarmBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = if (isSelected) SwiggyOrange else MintGreen
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = spot.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepNavy
                                )
                                Text(
                                    text = "${spot.area} · ${spot.seatingCapacity}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DeepNavyMuted
                                )
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Selected",
                                    tint = SwiggyOrange
                                )
                            }
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "4. Add an optional note",
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepNavy
                )
                OutlinedTextField(
                    value = draft.optionalMessage,
                    onValueChange = { msg -> onUpdateDraft { it.copy(optionalMessage = msg) } },
                    placeholder = { Text("e.g. Craving tandoori momos after OS lab") },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SwiggyOrange,
                        unfocusedBorderColor = WarmBorder,
                        focusedContainerColor = PureWhite,
                        unfocusedContainerColor = PureWhite
                    )
                )
            }

            SafetyReminderBanner(
                text = "Meetups are strictly in public PIET campus zones. Your personal contact details remain hidden."
            )
        }

        Surface(
            color = PureWhite,
            shadowElevation = 8.dp,
            border = BorderStroke(0.5.dp, WarmBorder)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Button(
                    onClick = onFindBuddyClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange)
                ) {
                    Icon(Icons.Rounded.Search, contentDescription = null)
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(
                        text = "FIND MY FOOD BUDDY",
                        style = MaterialTheme.typography.labelLarge,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}

@Composable
private fun AvailabilityToggleCard(
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        color = if (selected) MintGreenSoft else PureWhite,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.5.dp, if (selected) MintGreen else WarmBorder)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = if (selected) MintGreen else DeepNavy
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = DeepNavyMuted
            )
        }
    }
}
