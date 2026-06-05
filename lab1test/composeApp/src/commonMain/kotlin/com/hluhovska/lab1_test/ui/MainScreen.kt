package com.hluhovska.lab1_test.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List
import com.hluhovska.lab1_test.TimeZoneHelperImpl

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    val timeZoneHelper = remember { TimeZoneHelperImpl() }
    val selectedZones = remember { mutableStateListOf<String>() }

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
            0 -> TimezoneScreen(
                modifier = Modifier.padding(paddingValues),
                timeZoneHelper = timeZoneHelper,
                selectedZones = selectedZones,
                onAddZone = { zone ->
                    if (!selectedZones.contains(zone)) selectedZones.add(zone)
                },
                onRemoveZone = { zone -> selectedZones.remove(zone) }
            )
            1 -> MeetingScreen(
                modifier = Modifier.padding(paddingValues),
                timeZoneHelper = timeZoneHelper,
                selectedZones = selectedZones
            )
        }
    }
}