package com.hluhovska.lab1_test.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    label = { Text("Часові зони") },
                    icon = { Icon(Icons.Default.List, contentDescription = "Зони") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    label = { Text("Пошук зустрічі") },
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Зустріч") }
                )
            }
        }
    ) { paddingValues ->
        when (selectedTab) {
            0 -> TimezoneScreen(modifier = Modifier.padding(paddingValues))
            1 -> MeetingScreen(modifier = Modifier.padding(paddingValues))
        }
    }
}