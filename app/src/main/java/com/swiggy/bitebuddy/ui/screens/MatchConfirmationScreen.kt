package com.swiggy.bitebuddy.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Fastfood
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.model.BitePost
import com.swiggy.bitebuddy.model.StudentProfile
import com.swiggy.bitebuddy.ui.components.SafetyReminderBanner
import com.swiggy.bitebuddy.ui.components.StudentAvatar
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.MintGreenSoft
import com.swiggy.bitebuddy.ui.theme.PureWhite
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.WarmBorder
import com.swiggy.bitebuddy.ui.theme.WarmCream

@Composable
fun MatchConfirmationScreen(
    confirmedMatch: Pair<BitePost, StudentProfile>?,
    onOpenChat: (String) -> Unit,
    onViewMyBites: () -> Unit
) {
    val scale = remember { Animatable(0.55f) }
    LaunchedEffect(Unit) {
        scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
    }

    if (confirmedMatch == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No confirmed match selected.", color = DeepNavyMuted)
        }
        return
    }

    val (bite, buddy) = confirmedMatch

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .verticalScroll(rememberScrollState())
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .size(74.dp)
                .scale(scale.value)
                .clip(CircleShape)
                .background(MintGreenSoft),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = "Confirmed",
                tint = MintGreen,
                modifier = Modifier.size(44.dp)
            )
        }

        Text(
            text = "Bite Match Confirmed",
            style = MaterialTheme.typography.headlineLarge,
            color = DeepNavy,
            textAlign = TextAlign.Center
        )

        Text(
            text = "You and ${buddy.firstName} are all set to grab ${bite.food.displayName} together.",
            style = MaterialTheme.typography.bodyLarge,
            color = DeepNavyMuted,
            textAlign = TextAlign.Center
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = PureWhite,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, WarmBorder)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StudentAvatar(student = buddy, size = 54.dp)
                    Column {
                        Text(
                            text = "${buddy.firstName} · ${buddy.campus}",
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepNavy
                        )
                        Text(
                            text = "${buddy.branch} · ${buddy.year}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepNavyMuted
                        )
                    }
                }

                ConfirmationDetailRow(
                    icon = Icons.Rounded.Fastfood,
                    label = "Selected Food",
                    value = "${bite.food.displayName} (${bite.food.popularDish})"
                )
                ConfirmationDetailRow(
                    icon = Icons.Rounded.Schedule,
                    label = "Meetup Time",
                    value = bite.preferredTime
                )
                ConfirmationDetailRow(
                    icon = Icons.Rounded.LocationOn,
                    label = "Public Meetup Location",
                    value = "${bite.location.name} (${bite.location.area})"
                )
                if (bite.note.isNotBlank()) {
                    Surface(
                        color = WarmCream,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Note: ${bite.note}",
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepNavy
                        )
                    }
                }
            }
        }

        SafetyReminderBanner(
            text = "Temporary chat unlocked. Personal phone numbers and hostel details are never shared."
        )

        Button(
            onClick = { onOpenChat(bite.id) },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange)
        ) {
            Icon(Icons.Rounded.ChatBubble, contentDescription = null)
            Spacer(modifier = Modifier.size(8.dp))
            Text(
                text = "Open Temporary Chat",
                style = MaterialTheme.typography.labelLarge,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }

        OutlinedButton(
            onClick = onViewMyBites,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, WarmBorder)
        ) {
            Text("View in My Bites", color = DeepNavy)
        }
    }
}

@Composable
private fun ConfirmationDetailRow(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(icon, contentDescription = null, tint = SwiggyOrange, modifier = Modifier.size(20.dp))
        Column {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = DeepNavyMuted)
            Text(text = value, style = MaterialTheme.typography.titleMedium, color = DeepNavy)
        }
    }
}
