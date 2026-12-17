package com.swiggy.bitebuddy.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.swiggy.bitebuddy.ui.components.CompatibilityBadge
import com.swiggy.bitebuddy.ui.components.StudentAvatar
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.MintGreenSoft
import com.swiggy.bitebuddy.ui.theme.PureWhite
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeSoft
import com.swiggy.bitebuddy.ui.theme.WarmBorder
import com.swiggy.bitebuddy.ui.theme.WarmCream
import com.swiggy.bitebuddy.viewmodel.BiteBuddyUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MatchingScreen(
    uiState: BiteBuddyUiState,
    onBack: () -> Unit,
    onAcceptMatch: () -> Unit,
    onDeclineMatch: () -> Unit,
    onPostToBoard: () -> Unit,
    onRetry: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "matchingRadar")
    val radarScale1 by infiniteTransition.animateFloat(
        initialValue = 0.72f,
        targetValue = 1.32f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "radar1"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .padding(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = DeepNavy)
            }
            Column {
                Text(
                    text = "Finding Food Buddy",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DeepNavy
                )
                Text(
                    text = "${uiState.biteDraft.selectedFood.displayName} · PIET Campus",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeepNavyMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            when {
                uiState.isSearchingMatches -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Box(
                                modifier = Modifier
                                    .size(156.dp)
                                    .scale(radarScale1)
                                    .clip(CircleShape)
                                    .background(SwiggyOrange.copy(alpha = 0.14f))
                            )
                            Box(
                                modifier = Modifier
                                    .size(104.dp)
                                    .clip(CircleShape)
                                    .background(SwiggyOrangeSoft),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = uiState.biteDraft.selectedFood.icon,
                                    contentDescription = uiState.biteDraft.selectedFood.displayName,
                                    tint = SwiggyOrange,
                                    modifier = Modifier.size(46.dp)
                                )
                            }
                        }
                        Text(
                            text = "Matching your ${uiState.biteDraft.selectedFood.displayName} craving...",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepNavy,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Checking verified PIET students with compatible eating times.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepNavyMuted,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                uiState.currentCandidate != null -> {
                    val candidate = uiState.currentCandidate!!
                    AnimatedContent(targetState = candidate.id, label = "candidateCard") { _ ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = PureWhite,
                            shape = RoundedCornerShape(22.dp),
                            border = BorderStroke(1.dp, WarmBorder)
                        ) {
                            Column(
                                modifier = Modifier.padding(22.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Surface(
                                    color = MintGreenSoft,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "Suggestion ${uiState.currentMatchIndex + 1} of ${uiState.matchingCandidates.size}",
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MintGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                StudentAvatar(student = candidate, size = 82.dp)

                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = candidate.firstName,
                                            style = MaterialTheme.typography.headlineLarge,
                                            color = DeepNavy
                                        )
                                        Icon(
                                            Icons.Rounded.Verified,
                                            contentDescription = "Verified",
                                            tint = MintGreen,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Text(
                                        text = "${candidate.branch} · ${candidate.year} · ${candidate.campus}",
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = DeepNavyMuted
                                    )
                                }

                                CompatibilityBadge(score = candidate.matchCompatibility)

                                Text(
                                    text = "\"${candidate.bio}\"",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = DeepNavy,
                                    textAlign = TextAlign.Center
                                )

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    candidate.cravings.forEach { food ->
                                        val isSame = food == uiState.biteDraft.selectedFood
                                        Surface(
                                            color = if (isSame) SwiggyOrangeSoft else food.softBgColor,
                                            shape = RoundedCornerShape(50),
                                            border = if (isSame) BorderStroke(1.dp, SwiggyOrange) else null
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
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }
                                }

                                Surface(
                                    color = WarmCream,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(Icons.Rounded.Schedule, contentDescription = null, tint = SwiggyOrange, modifier = Modifier.size(16.dp))
                                            Text(candidate.availability, style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                                        }
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = MintGreen, modifier = Modifier.size(16.dp))
                                            Text(candidate.favoriteSpot, style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = onDeclineMatch,
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(50.dp),
                                        shape = RoundedCornerShape(14.dp),
                                        border = BorderStroke(1.dp, WarmBorder)
                                    ) {
                                        Icon(Icons.Rounded.Close, contentDescription = null, tint = DeepNavyMuted)
                                        Spacer(modifier = Modifier.size(6.dp))
                                        Text("Skip", color = DeepNavy)
                                    }
                                    Button(
                                        onClick = onAcceptMatch,
                                        modifier = Modifier
                                            .weight(1.3f)
                                            .height(50.dp),
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = MintGreen)
                                    ) {
                                        Icon(Icons.Rounded.Check, contentDescription = null)
                                        Spacer(modifier = Modifier.size(6.dp))
                                        Text("Accept Match", style = MaterialTheme.typography.labelLarge)
                                    }
                                }
                            }
                        }
                    }
                }

                else -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RestaurantMenu,
                            contentDescription = null,
                            tint = DeepNavyMuted,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            text = "You have seen all current suggestions",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepNavy,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Post your bite to the PIET campus board so other students can request to join.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepNavyMuted,
                            textAlign = TextAlign.Center
                        )
                        Button(
                            onClick = onPostToBoard,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange)
                        ) {
                            Text("Post to PIET Campus Board")
                        }
                        OutlinedButton(
                            onClick = onRetry,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Search Again", color = DeepNavy)
                        }
                    }
                }
            }
        }
    }
}
