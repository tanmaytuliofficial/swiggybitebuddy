package com.swiggy.bitebuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.swiggy.bitebuddy.navigation.BiteBuddyApp
import com.swiggy.bitebuddy.ui.theme.BiteBuddyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BiteBuddyTheme {
                BiteBuddyApp()
            }
        }
    }
}
