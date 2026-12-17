package com.swiggy.bitebuddy.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.model.StudentProfile
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.MintGreenSoft
import com.swiggy.bitebuddy.ui.theme.PureWhite
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeDark
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeSoft
import com.swiggy.bitebuddy.ui.theme.WarmBorder

@Composable
fun BiteBuddyLogo(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .shadow(8.dp, RoundedCornerShape(size * 0.28f), ambientColor = SwiggyOrange.copy(alpha = 0.28f))
            .clip(RoundedCornerShape(size * 0.28f))
            .background(
                Brush.linearGradient(
                    colors = listOf(SwiggyOrange, SwiggyOrangeDark)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size * 0.58f)) {
            val w = this.size.width
            val h = this.size.height
            val stroke = Stroke(width = w * 0.11f, cap = StrokeCap.Round)

            // Outer plate / bite ring with an open bite notch
            drawArc(
                color = PureWhite,
                startAngle = 35f,
                sweepAngle = 290f,
                useCenter = false,
                topLeft = Offset(w * 0.08f, h * 0.08f),
                size = Size(w * 0.84f, h * 0.84f),
                style = stroke
            )

            // Inner two companion dots (two buddies sharing a table)
            drawCircle(
                color = PureWhite,
                radius = w * 0.10f,
                center = Offset(w * 0.40f, h * 0.50f)
            )
            drawCircle(
                color = PureWhite,
                radius = w * 0.10f,
                center = Offset(w * 0.64f, h * 0.50f)
            )
        }
    }
}

@Composable
fun BrandHeaderBar(
    campus: String,
    rightAction: @Composable () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            BiteBuddyLogo(size = 36.dp)
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "BITE BUDDY",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.6.sp,
                        color = DeepNavy
                    )
                    VerifiedCampusBadge(campus = campus)
                }
                Text(
                    text = "Good food. Better company.",
                    style = MaterialTheme.typography.labelSmall,
                    color = DeepNavyMuted
                )
            }
        }
        rightAction()
    }
}

@Composable
fun VerifiedCampusBadge(
    campus: String = "PIET",
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = MintGreenSoft,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Verified,
                contentDescription = "Verified",
                tint = MintGreen,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = "$campus Verified",
                style = MaterialTheme.typography.labelSmall,
                color = MintGreen,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun StudentAvatar(
    student: StudentProfile,
    size: Dp = 52.dp,
    modifier: Modifier = Modifier
) {
    val accent = Color(student.avatarColorHex)
    Box(modifier = modifier.size(size)) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(accent.copy(alpha = 0.12f))
                .border(1.5.dp, accent.copy(alpha = 0.65f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = student.initials,
                fontSize = (size.value * 0.34f).sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.5.sp,
                color = accent
            )
        }
        if (student.isAvailableNow) {
            Box(
                modifier = Modifier
                    .size(13.dp)
                    .align(Alignment.BottomEnd)
                    .clip(CircleShape)
                    .background(MintGreen)
                    .border(2.dp, PureWhite, CircleShape)
            )
        }
    }
}

@Composable
fun FoodCategoryChip(
    category: FoodCategory,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = if (selected) DeepNavy else PureWhite,
        label = "chipBg"
    )
    val textColor by animateColorAsState(
        targetValue = if (selected) PureWhite else DeepNavy,
        label = "chipText"
    )
    val iconColor by animateColorAsState(
        targetValue = if (selected) SwiggyOrange else category.accentColor,
        label = "chipIcon"
    )
    val scale by animateFloatAsState(
        targetValue = if (selected) 1.02f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "chipScale"
    )

    Surface(
        modifier = modifier
            .scale(scale)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        color = bgColor,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, if (selected) DeepNavy else WarmBorder),
        shadowElevation = if (selected) 3.dp else 0.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Icon(
                imageVector = category.icon,
                contentDescription = category.displayName,
                tint = iconColor,
                modifier = Modifier.size(17.dp)
            )
            Text(
                text = category.displayName,
                style = MaterialTheme.typography.labelLarge,
                color = textColor
            )
        }
    }
}

@Composable
fun CompatibilityBadge(
    score: Int,
    modifier: Modifier = Modifier
) {
    val isHigh = score >= 90
    Surface(
        modifier = modifier,
        color = if (isHigh) MintGreenSoft else SwiggyOrangeSoft,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, (if (isHigh) MintGreen else SwiggyOrange).copy(alpha = 0.22f))
    ) {
        Text(
            text = "$score% Match",
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = if (isHigh) MintGreen else SwiggyOrangeDark,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun SafetyReminderBanner(
    text: String,
    onShieldClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onShieldClick != null) Modifier.clickable(onClick = onShieldClick) else Modifier),
        color = MintGreenSoft,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Shield,
                contentDescription = "Safety",
                tint = MintGreen,
                modifier = Modifier.size(19.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = DeepNavy,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val isProminent: Boolean = false
)

val bottomNavItems = listOf(
    BottomNavItem("home", "HOME", Icons.Rounded.Home),
    BottomNavItem("discover", "DISCOVER", Icons.Rounded.Explore),
    BottomNavItem("post_bite", "POST A BITE", Icons.Rounded.Add, isProminent = true),
    BottomNavItem("my_bites", "MY BITES", Icons.Rounded.RestaurantMenu),
    BottomNavItem("profile", "PROFILE", Icons.Rounded.Person)
)

@Composable
fun BiteBuddyBottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    Surface(
        color = PureWhite,
        shadowElevation = 10.dp,
        border = BorderStroke(0.5.dp, WarmBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            bottomNavItems.forEach { item ->
                val selected = currentRoute == item.route
                if (item.isProminent) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .offset(y = (-4).dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onNavigate(item.route) }
                            .padding(horizontal = 6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .shadow(6.dp, CircleShape, ambientColor = SwiggyOrange.copy(alpha = 0.4f))
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        listOf(SwiggyOrange, SwiggyOrangeDark)
                                    )
                                )
                                .border(2.dp, PureWhite, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label,
                                tint = PureWhite,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected) SwiggyOrange else DeepNavy,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 10.sp,
                            maxLines = 1
                        )
                    }
                } else {
                    val tint = if (selected) SwiggyOrange else DeepNavyMuted
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onNavigate(item.route) }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                            tint = tint,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = tint,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 10.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}
