package com.swiggy.bitebuddy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.NoMeals
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.model.AvailabilityFilter
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.model.StudentProfile
import com.swiggy.bitebuddy.ui.components.CompatibilityBadge
import com.swiggy.bitebuddy.ui.components.FoodCategoryChip
import com.swiggy.bitebuddy.ui.components.StudentAvatar
import com.swiggy.bitebuddy.ui.theme.CoralRed
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.PureWhite
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeDark
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeSoft
import com.swiggy.bitebuddy.ui.theme.WarmBorder
import com.swiggy.bitebuddy.ui.theme.WarmCream
import com.swiggy.bitebuddy.viewmodel.BiteBuddyUiState

@Composable
fun DiscoverScreen(
    uiState: BiteBuddyUiState,
    onSearchChange: (String) -> Unit,
    onSelectCategory: (FoodCategory?) -> Unit,
    onSelectAvailability: (AvailabilityFilter) -> Unit,
    onResetFilters: () -> Unit,
    onInviteBuddy: (StudentProfile) -> Unit,
    onBlockBuddy: (String, String) -> Unit,
    onReportBuddy: (String, String, String) -> Unit
) {
    var reportTarget by remember { mutableStateOf<StudentProfile?>(null) }
    val filtered = uiState.filteredBuddies

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(top = 18.dp, bottom = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                Text(
                    text = "CAMPUS FEED",
                    style = MaterialTheme.typography.labelSmall,
                    color = SwiggyOrangeDark,
                    letterSpacing = 0.8.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Discover PIET Buddies",
                    style = MaterialTheme.typography.headlineLarge,
                    color = DeepNavy
                )
                Text(
                    text = "${filtered.size} verified students match your filters",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeepNavyMuted
                )
            }

            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchChange,
                placeholder = { Text("Search name, branch, or craving...") },
                leadingIcon = {
                    Icon(Icons.Rounded.Search, contentDescription = null, tint = SwiggyOrange)
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Clear", tint = DeepNavyMuted)
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SwiggyOrange,
                    unfocusedBorderColor = WarmBorder,
                    focusedContainerColor = PureWhite,
                    unfocusedContainerColor = PureWhite
                )
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AvailabilityFilter.entries.forEach { filter ->
                    val selected = uiState.availabilityFilter == filter
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { onSelectAvailability(filter) },
                        color = if (selected) DeepNavy else PureWhite,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, if (selected) DeepNavy else WarmBorder)
                    ) {
                        Text(
                            text = filter.label,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) PureWhite else DeepNavy
                        )
                    }
                }
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(FoodCategory.entries) { category ->
                FoodCategoryChip(
                    category = category,
                    selected = uiState.selectedCategoryFilter == category,
                    onClick = { onSelectCategory(category) }
                )
            }
        }

        if (filtered.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.NoMeals,
                        contentDescription = null,
                        tint = DeepNavyMuted,
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = "No matching food buddies right now",
                        style = MaterialTheme.typography.titleLarge,
                        color = DeepNavy
                    )
                    Text(
                        text = "Try clearing a filter or post your own bite so others can find you.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepNavyMuted
                    )
                    Button(
                        onClick = onResetFilters,
                        colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Reset All Filters")
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(filtered, key = { it.id }) { buddy ->
                    DiscoverStudentCard(
                        buddy = buddy,
                        onInvite = { onInviteBuddy(buddy) },
                        onReportClick = { reportTarget = buddy }
                    )
                }
            }
        }
    }

    reportTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { reportTarget = null },
            title = { Text("Safety Actions · ${target.firstName}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Personal contact info is never shared. If someone makes you uncomfortable, block or report them immediately.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    OutlinedButton(
                        onClick = {
                            onBlockBuddy(target.id, target.firstName)
                            reportTarget = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        border = BorderStroke(1.dp, CoralRed)
                    ) {
                        Text("Block ${target.firstName}", color = CoralRed)
                    }
                    Button(
                        onClick = {
                            onReportBuddy(target.id, target.firstName, "Inappropriate behavior")
                            reportTarget = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = CoralRed)
                    ) {
                        Text("Report & Block")
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { reportTarget = null }) {
                    Text("Close")
                }
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DiscoverStudentCard(
    buddy: StudentProfile,
    onInvite: () -> Unit,
    onReportClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = PureWhite,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, WarmBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StudentAvatar(student = buddy, size = 52.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = buddy.firstName,
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepNavy
                        )
                        if (buddy.isVerified) {
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = "Verified",
                                tint = MintGreen,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Text(
                        text = "${buddy.branch} · ${buddy.year} · ${buddy.campus}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepNavyMuted
                    )
                }
                CompatibilityBadge(score = buddy.matchCompatibility)
            }

            Text(
                text = buddy.bio,
                style = MaterialTheme.typography.bodyLarge,
                color = DeepNavy
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                buddy.cravings.forEach { food ->
                    Surface(
                        color = food.softBgColor,
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = food.icon,
                                contentDescription = null,
                                tint = food.accentColor,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = food.displayName,
                                style = MaterialTheme.typography.labelSmall,
                                color = DeepNavy,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = if (buddy.isAvailableNow) MintGreen else SwiggyOrangeDark,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = buddy.availability,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (buddy.isAvailableNow) MintGreen else SwiggyOrangeDark
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = DeepNavyMuted,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = buddy.favoriteSpot,
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepNavyMuted
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onInvite,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange)
                ) {
                    Text("Invite for a Bite", style = MaterialTheme.typography.labelLarge)
                }
                IconButton(
                    onClick = onReportClick,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(SwiggyOrangeSoft.copy(alpha = 0.55f))
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Flag,
                        contentDescription = "Block or Report",
                        tint = DeepNavyMuted,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
