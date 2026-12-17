package com.swiggy.bitebuddy.ui.screens

import androidx.compose.animation.core.Animatable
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.ui.components.BiteBuddyLogo
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.MintGreenSoft
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeSoft
import com.swiggy.bitebuddy.ui.theme.WarmCream
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    val logoScale = remember { Animatable(0.65f) }
    val contentAlpha = remember { Animatable(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "splashPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    LaunchedEffect(Unit) {
        logoScale.animateTo(1f, animationSpec = tween(550, easing = FastOutSlowInEasing))
        contentAlpha.animateTo(1f, animationSpec = tween(450))
        delay(1250)
        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(WarmCream, SwiggyOrangeSoft.copy(alpha = 0.45f), WarmCream)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(240.dp)
                .scale(pulseScale)
                .clip(CircleShape)
                .background(SwiggyOrange.copy(alpha = 0.07f))
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            BiteBuddyLogo(
                size = 88.dp,
                modifier = Modifier.scale(logoScale.value)
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "BITE BUDDY",
                style = MaterialTheme.typography.displayLarge,
                color = DeepNavy,
                letterSpacing = 1.8.sp,
                modifier = Modifier.alpha(contentAlpha.value)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Good food. Better company.",
                style = MaterialTheme.typography.titleLarge,
                color = SwiggyOrange,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.alpha(contentAlpha.value)
            )

            Spacer(modifier = Modifier.height(28.dp))

            Surface(
                color = MintGreenSoft,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.25f)),
                modifier = Modifier.alpha(contentAlpha.value)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = null,
                        tint = MintGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "SWIGGY CAMPUS PILOT · PIET",
                        style = MaterialTheme.typography.labelSmall,
                        color = MintGreen,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.6.sp
                    )
                }
            }
        }

        Text(
            text = "Food-first campus discovery · Verified students only",
            style = MaterialTheme.typography.bodyMedium,
            color = DeepNavyMuted,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 36.dp)
                .alpha(contentAlpha.value)
        )
    }
}
