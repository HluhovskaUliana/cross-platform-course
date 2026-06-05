package com.hluhovska.lab1_test.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hluhovska.lab1_test.TimeZoneHelperImpl

@Composable
fun TimezoneScreen(modifier: Modifier = Modifier) {
    var showDialog by remember { mutableStateOf(false) }

    // Ініціалізуємо твій хелпер з попередньої лабораторної
    val timeZoneHelper = remember { TimeZoneHelperImpl() }

    // Беремо поточну зону користувача (налаштуй метод відповідно до свого TimeZoneHelper)
    val myCurrentZone = remember { timeZoneHelper.currentTimeZone() }

    // Список обраних користувачем зон
    val selectedZones = remember { mutableStateListOf<String>() }

    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Додати")
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            // Карточка користувача
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Ваша поточна часова зона:", style = MaterialTheme.typography.titleMedium)
                    Text(myCurrentZone, style = MaterialTheme.typography.bodyLarge)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Обрані часові зони:", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))

            // Список доданих зон
            LazyColumn {
                items(selectedZones) { zone ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Text(text = zone, modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }
    }

    // Діалог вибору нових зон
    if (showDialog) {
        TimezoneDialog(
            timeZoneHelper = timeZoneHelper,
            onDismiss = { showDialog = false },
            onZoneSelected = { newZone ->
                if (!selectedZones.contains(newZone)) {
                    selectedZones.add(newZone)
                }
                showDialog = false
            }
        )
    }
}