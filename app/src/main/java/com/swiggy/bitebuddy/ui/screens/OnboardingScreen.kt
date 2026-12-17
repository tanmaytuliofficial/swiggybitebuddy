package com.swiggy.bitebuddy.ui.screens

import androidx.compose.animation.AnimatedContent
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.swiggy.bitebuddy.data.MockRepository
import com.swiggy.bitebuddy.model.FoodCategory
import com.swiggy.bitebuddy.ui.components.BiteBuddyLogo
import com.swiggy.bitebuddy.ui.components.FoodCategoryChip
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.MintGreenSoft
import com.swiggy.bitebuddy.ui.theme.PureWhite
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeSoft
import com.swiggy.bitebuddy.ui.theme.WarmBorder
import com.swiggy.bitebuddy.ui.theme.WarmCream
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    onComplete: (firstName: String, branch: String, year: String, college: String, foods: List<FoodCategory>) -> Unit
) {
    var step by remember { mutableIntStateOf(0) }
    var selectedCampus by remember { mutableStateOf("PIET") }
    var studentIdInput by remember { mutableStateOf("PIET22CS048") }
    var isVerifying by remember { mutableStateOf(false) }
    var isVerified by remember { mutableStateOf(false) }

    var firstName by remember { mutableStateOf("Aryan") }
    var selectedBranch by remember { mutableStateOf("CSE") }
    var selectedYear by remember { mutableStateOf("3rd Year") }
    val selectedFoods = remember {
        mutableStateListOf(FoodCategory.MOMOS, FoodCategory.PIZZA, FoodCategory.CHINESE)
    }

    val scope = rememberCoroutineScope()
    val totalSteps = 4

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .padding(20.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (step > 0) {
                IconButton(onClick = { step-- }) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = DeepNavy)
                }
            } else {
                Spacer(modifier = Modifier.size(48.dp))
            }
            Text(
                text = "STEP ${step + 1} OF $totalSteps",
                style = MaterialTheme.typography.labelSmall,
                letterSpacing = 0.8.sp,
                fontWeight = FontWeight.Bold,
                color = DeepNavyMuted
            )
            Text(
                text = "PIET PILOT",
                style = MaterialTheme.typography.labelSmall,
                letterSpacing = 0.6.sp,
                color = SwiggyOrange,
                fontWeight = FontWeight.Bold
            )
        }

        LinearProgressIndicator(
            progress = { (step + 1) / totalSteps.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp)
                .clip(RoundedCornerShape(50)),
            color = SwiggyOrange,
            trackColor = WarmBorder
        )

        Spacer(modifier = Modifier.height(22.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            AnimatedContent(targetState = step, label = "onboardingStep") { currentStep ->
                when (currentStep) {
                    0 -> {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            BiteBuddyLogo(size = 64.dp)
                            Text(
                                text = "Welcome to BITE BUDDY",
                                style = MaterialTheme.typography.headlineLarge,
                                color = DeepNavy
                            )
                            Text(
                                text = "Good food. Better company. Discover verified PIET students who share your exact craving right now.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = DeepNavyMuted
                            )

                            OnboardingHighlightCard(
                                icon = Icons.Rounded.Restaurant,
                                title = "Food-First Social Discovery",
                                desc = "Craving momos at 5 PM while friends are busy? Match with verified PIET students with the same craving."
                            )
                            OnboardingHighlightCard(
                                icon = Icons.Rounded.Shield,
                                title = "Not Dating. Not Group Ordering.",
                                desc = "Strictly campus food companionship at approved public spots like Central Canteen and Nescafe Lawn."
                            )
                            OnboardingHighlightCard(
                                icon = Icons.Rounded.Groups,
                                title = "Verified Campus Circle",
                                desc = "Only verified college students can join. Personal contact info is never exposed."
                            )
                        }
                    }

                    1 -> {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Text(
                                text = "Select & Verify Campus",
                                style = MaterialTheme.typography.headlineLarge,
                                color = DeepNavy
                            )
                            Text(
                                text = "Initial pilot campus is PIET. Verify your student ID to unlock campus food discovery.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = DeepNavyMuted
                            )

                            MockRepository.pilotCampuses.forEach { campus ->
                                val isPiet = campus.startsWith("PIET")
                                val isSelected = isPiet && selectedCampus == "PIET"
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable(enabled = isPiet) { selectedCampus = "PIET" },
                                    color = if (isSelected) SwiggyOrangeSoft else PureWhite,
                                    shape = RoundedCornerShape(16.dp),
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (isSelected) SwiggyOrange else WarmBorder
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.School,
                                            contentDescription = null,
                                            tint = if (isPiet) SwiggyOrange else DeepNavyMuted
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = campus,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = if (isPiet) DeepNavy else DeepNavyMuted
                                            )
                                            if (isPiet) {
                                                Text(
                                                    text = "Active Pilot Campus · 240+ Verified Students",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MintGreen
                                                )
                                            }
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

                            Spacer(modifier = Modifier.height(4.dp))

                            OutlinedTextField(
                                value = studentIdInput,
                                onValueChange = {
                                    studentIdInput = it
                                    isVerified = false
                                },
                                label = { Text("PIET Roll Number / College Email") },
                                placeholder = { Text("e.g. PIET22CS048") },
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

                            if (isVerified) {
                                Surface(
                                    color = MintGreenSoft,
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.3f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(
                                            Icons.Rounded.Verified,
                                            contentDescription = null,
                                            tint = MintGreen
                                        )
                                        Column {
                                            Text(
                                                text = "PIET Student Status Verified",
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MintGreen
                                            )
                                            Text(
                                                text = "ID $studentIdInput confirmed via campus directory.",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = DeepNavy
                                            )
                                        }
                                    }
                                }
                            } else {
                                OutlinedButton(
                                    onClick = {
                                        if (!isVerifying) {
                                            isVerifying = true
                                            scope.launch {
                                                delay(750)
                                                isVerifying = false
                                                isVerified = true
                                            }
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.5.dp, MintGreen)
                                ) {
                                    if (isVerifying) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(18.dp),
                                            strokeWidth = 2.dp,
                                            color = MintGreen
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Verifying with PIET...", color = MintGreen)
                                    } else {
                                        Icon(Icons.Rounded.Shield, contentDescription = null, tint = MintGreen)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Verify College ID", color = MintGreen, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }

                    2 -> {
                        val branches = listOf("CSE", "IT", "AI & DS", "ECE", "ME", "Civil", "MBA")
                        val years = listOf("1st Year", "2nd Year", "3rd Year", "4th Year")
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Text(
                                text = "Student Profile Setup",
                                style = MaterialTheme.typography.headlineLarge,
                                color = DeepNavy
                            )
                            Text(
                                text = "Only your first name, branch, and year are shown to campus buddies.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = DeepNavyMuted
                            )

                            OutlinedTextField(
                                value = firstName,
                                onValueChange = { firstName = it },
                                label = { Text("First Name") },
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

                            Text(
                                text = "Branch",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepNavy
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                branches.forEach { branch ->
                                    val selected = selectedBranch == branch
                                    Surface(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { selectedBranch = branch },
                                        color = if (selected) DeepNavy else PureWhite,
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, if (selected) DeepNavy else WarmBorder)
                                    ) {
                                        Text(
                                            text = branch,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                            color = if (selected) PureWhite else DeepNavy,
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                }
                            }

                            Text(
                                text = "Year",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepNavy
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                years.forEach { year ->
                                    val selected = selectedYear == year
                                    Surface(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { selectedYear = year },
                                        color = if (selected) SwiggyOrange else PureWhite,
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, if (selected) SwiggyOrange else WarmBorder)
                                    ) {
                                        Text(
                                            text = year,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                            color = if (selected) PureWhite else DeepNavy,
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                }
                            }
                        }
                    }

                    else -> {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Icon(
                                imageVector = Icons.Rounded.Restaurant,
                                contentDescription = null,
                                tint = SwiggyOrange,
                                modifier = Modifier.size(34.dp)
                            )
                            Text(
                                text = "What do you crave?",
                                style = MaterialTheme.typography.headlineLarge,
                                color = DeepNavy
                            )
                            Text(
                                text = "Pick at least 2 favorites so we can match you with compatible PIET food buddies.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = DeepNavyMuted
                            )

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                FoodCategory.entries.forEach { category ->
                                    val isSelected = category in selectedFoods
                                    FoodCategoryChip(
                                        category = category,
                                        selected = isSelected,
                                        onClick = {
                                            if (isSelected && selectedFoods.size > 1) {
                                                selectedFoods.remove(category)
                                            } else if (!isSelected) {
                                                selectedFoods.add(category)
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (step < totalSteps - 1) {
                    if (step == 1 && !isVerified) {
                        isVerified = true
                    }
                    step++
                } else {
                    onComplete(firstName, selectedBranch, selectedYear, selectedCampus, selectedFoods.toList())
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SwiggyOrange)
        ) {
            Text(
                text = when (step) {
                    0 -> "Get Started"
                    totalSteps - 1 -> "Start Discovering Food Buddies"
                    else -> "Continue"
                },
                style = MaterialTheme.typography.labelLarge,
                fontSize = 15.sp
            )
        }
    }
}

@Composable
private fun OnboardingHighlightCard(
    icon: ImageVector,
    title: String,
    desc: String
) {
    Surface(
        color = PureWhite,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, WarmBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(SwiggyOrangeSoft),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = SwiggyOrange, modifier = Modifier.size(22.dp))
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepNavy
                )
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeepNavyMuted
                )
            }
        }
    }
}
