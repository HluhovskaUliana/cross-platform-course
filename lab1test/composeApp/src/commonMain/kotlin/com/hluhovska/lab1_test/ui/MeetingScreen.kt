package com.hluhovska.lab1_test.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MeetingScreen(modifier: Modifier = Modifier) {
    var startHour by remember { mutableStateOf(9) }
    var endHour by remember { mutableStateOf(18) }
    var showResult by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Інтервал підходящого часу зустрічі", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(16.dp))

        // Початок інтервалу
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Початок: $startHour:00")
            Spacer(modifier = Modifier.width(8.dp))
            Slider(value = startHour.toFloat(), onValueChange = { startHour = it.toInt() }, valueRange = 0f..23f, modifier = Modifier.width(160.dp))
        }

        // Кінець інтервалу
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Кінець: $endHour:00")
            Spacer(modifier = Modifier.width(8.dp))
            Slider(value = endHour.toFloat(), onValueChange = { endHour = it.toInt() }, valueRange = 0f..23f, modifier = Modifier.width(160.dp))
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { showResult = true }) {
            Text("Знайти підходящий час")
        }
    }

    if (showResult) {
        AlertDialog(
            onDismissRequest = { showResult = false },
            title = { Text("Результат пошуку") },
            text = { Text("Оптимальний час для зустрічі знайдено в інтервалі з $startHour:00 до $endHour:00.") },
            confirmButton = {
                Button(onClick = { showResult = false }) { Text("ОК") }
            }
        )
    }
}