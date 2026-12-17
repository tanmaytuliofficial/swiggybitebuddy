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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.swiggy.bitebuddy.data.MockRepository
import com.swiggy.bitebuddy.model.BitePost
import com.swiggy.bitebuddy.model.ChatMessage
import com.swiggy.bitebuddy.ui.components.StudentAvatar
import com.swiggy.bitebuddy.ui.theme.CoralRed
import com.swiggy.bitebuddy.ui.theme.DeepNavy
import com.swiggy.bitebuddy.ui.theme.DeepNavyMuted
import com.swiggy.bitebuddy.ui.theme.MintGreen
import com.swiggy.bitebuddy.ui.theme.MintGreenSoft
import com.swiggy.bitebuddy.ui.theme.PureWhite
import com.swiggy.bitebuddy.ui.theme.SwiggyOrange
import com.swiggy.bitebuddy.ui.theme.SwiggyOrangeSoft
import com.swiggy.bitebuddy.ui.theme.WarmBorder
import com.swiggy.bitebuddy.ui.theme.WarmCream

@Composable
fun ChatScreen(
    bite: BitePost?,
    messages: List<ChatMessage>,
    onBack: () -> Unit,
    onSendMessage: (String) -> Unit,
    onReportBuddy: (String, String, String) -> Unit
) {
    var messageInput by remember { mutableStateOf("") }
    var showSafetyDialog by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    if (bite == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Chat not found.", color = DeepNavyMuted)
        }
        return
    }

    val buddy = bite.matchedBuddy

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        Surface(
            color = PureWhite,
            shadowElevation = 3.dp,
            border = BorderStroke(0.5.dp, WarmBorder)
        ) {
            Column(modifier = Modifier.padding(bottom = 10.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = DeepNavy)
                    }
                    if (buddy != null) {
                        StudentAvatar(student = buddy, size = 40.dp)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = buddy?.firstName ?: "Campus Buddy",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepNavy
                        )
                        Text(
                            text = "Temporary Meetup Chat · Auto-expires",
                            style = MaterialTheme.typography.labelSmall,
                            color = MintGreen
                        )
                    }
                    IconButton(onClick = { showSafetyDialog = true }) {
                        Icon(Icons.Rounded.Shield, contentDescription = "Safety", tint = MintGreen)
                    }
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    color = SwiggyOrangeSoft.copy(alpha = 0.7f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = bite.food.icon,
                                contentDescription = null,
                                tint = bite.food.accentColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = bite.food.displayName,
                                style = MaterialTheme.typography.labelLarge,
                                color = DeepNavy
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.Schedule, contentDescription = null, tint = SwiggyOrange, modifier = Modifier.size(14.dp))
                            Text(bite.preferredTime, style = MaterialTheme.typography.labelSmall, color = DeepNavy)
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = MintGreen, modifier = Modifier.size(14.dp))
                            Text(bite.location.name.substringBefore(" "), style = MaterialTheme.typography.labelSmall, color = DeepNavy)
                        }
                    }
                }
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                if (msg.isSystemReminder) {
                    Surface(
                        color = MintGreenSoft,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MintGreen.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(Icons.Rounded.Shield, contentDescription = null, tint = MintGreen, modifier = Modifier.size(18.dp))
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepNavy
                            )
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.senderIsMe) Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            color = if (msg.senderIsMe) SwiggyOrange else PureWhite,
                            shape = RoundedCornerShape(
                                topStart = 16.dp,
                                topEnd = 16.dp,
                                bottomStart = if (msg.senderIsMe) 16.dp else 4.dp,
                                bottomEnd = if (msg.senderIsMe) 4.dp else 16.dp
                            ),
                            border = if (msg.senderIsMe) null else BorderStroke(1.dp, WarmBorder),
                            modifier = Modifier.widthIn(max = 280.dp)
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (msg.senderIsMe) PureWhite else DeepNavy
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = msg.timestamp,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (msg.senderIsMe) PureWhite.copy(alpha = 0.78f) else DeepNavyMuted
                                )
                            }
                        }
                    }
                }
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(MockRepository.conversationStarters) { starter ->
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onSendMessage(starter) },
                    color = PureWhite,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Text(
                        text = starter,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepNavy,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Surface(
            color = PureWhite,
            shadowElevation = 6.dp,
            border = BorderStroke(0.5.dp, WarmBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = messageInput,
                    onValueChange = { messageInput = it },
                    placeholder = { Text("Message ${buddy?.firstName ?: "buddy"}...") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SwiggyOrange,
                        unfocusedBorderColor = WarmBorder,
                        focusedContainerColor = WarmCream,
                        unfocusedContainerColor = WarmCream
                    )
                )
                IconButton(
                    onClick = {
                        if (messageInput.isNotBlank()) {
                            onSendMessage(messageInput)
                            messageInput = ""
                        }
                    },
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(SwiggyOrange)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send", tint = PureWhite)
                }
            }
        }
    }

    if (showSafetyDialog && buddy != null) {
        AlertDialog(
            onDismissRequest = { showSafetyDialog = false },
            title = { Text("Meetup Safety · ${buddy.firstName}") },
            text = {
                Text(
                    "This temporary chat auto-expires after your meetup. Never share your phone number or hostel room. Need to report or block ${buddy.firstName}?"
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onReportBuddy(buddy.id, buddy.firstName, "Reported from chat")
                        showSafetyDialog = false
                        onBack()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CoralRed)
                ) {
                    Text("Report & Block")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSafetyDialog = false }) {
                    Text("Keep Chatting")
                }
            }
        )
    }
}
