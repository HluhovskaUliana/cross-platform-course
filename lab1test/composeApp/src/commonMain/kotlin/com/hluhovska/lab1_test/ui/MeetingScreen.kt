package com.hluhovska.lab1_test.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hluhovska.lab1_test.TimeZoneHelper

@Composable
fun MeetingScreen(
    modifier: Modifier = Modifier,
    timeZoneHelper: TimeZoneHelper,
    selectedZones: List<String>
) {
    var startHour by remember { mutableStateOf(9) }
    var endHour by remember { mutableStateOf(18) }
    var startHourText by remember { mutableStateOf("9") }
    var endHourText by remember { mutableStateOf("18") }
    var searchResult by remember { mutableStateOf<List<Int>?>(null) }

    fun clampHour(h: Int) = h.coerceIn(0, 23)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Пошук зручного часу зустрічі",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (selectedZones.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
            ) {
                Text(
                    text = "Додайте хоча б одну часову зону на вкладці \"Часові зони\"",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Text(
                    text = "Обрані зони: ${selectedZones.joinToString(", ")}",
                    modifier = Modifier.padding(12.dp),
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Start hour controls
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Початок робочого дня",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledIconButton(
                        onClick = {
                            startHour = clampHour(startHour - 1)
                            startHourText = startHour.toString()
                        }
                    ) {
                        Text("−", fontSize = 20.sp)
                    }
                    OutlinedTextField(
                        value = startHourText,
                        onValueChange = { raw ->
                            startHourText = raw
                            raw.toIntOrNull()?.let { v ->
                                startHour = clampHour(v)
                            }
                        },
                        modifier = Modifier.width(80.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        suffix = { Text(":00") },
                        textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center, fontSize = 18.sp)
                    )
                    FilledIconButton(
                        onClick = {
                            startHour = clampHour(startHour + 1)
                            startHourText = startHour.toString()
                        }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "збільшити")
                    }
                    Text(
                        text = "${startHour}:00",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Light,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // End hour controls
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Кінець робочого дня",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledIconButton(
                        onClick = {
                            endHour = clampHour(endHour - 1)
                            endHourText = endHour.toString()
                        }
                    ) {
                        Text("−", fontSize = 20.sp)
                    }
                    OutlinedTextField(
                        value = endHourText,
                        onValueChange = { raw ->
                            endHourText = raw
                            raw.toIntOrNull()?.let { v ->
                                endHour = clampHour(v)
                            }
                        },
                        modifier = Modifier.width(80.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        suffix = { Text(":00") },
                        textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center, fontSize = 18.sp)
                    )
                    FilledIconButton(
                        onClick = {
                            endHour = clampHour(endHour + 1)
                            endHourText = endHour.toString()
                        }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "збільшити")
                    }
                    Text(
                        text = "${endHour}:00",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Light,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                searchResult = if (selectedZones.isNotEmpty()) {
                    timeZoneHelper.search(
                        startHour = minOf(startHour, endHour),
                        endHour = maxOf(startHour, endHour),
                        timezoneStrings = selectedZones
                    )
                } else emptyList()
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = selectedZones.isNotEmpty()
        ) {
            Text("Знайти підходящий час", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Results
        searchResult?.let { result ->
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = if (result.isNotEmpty())
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (result.isNotEmpty()) "Підходящі години:" else "Не знайдено",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (result.isNotEmpty())
                            MaterialTheme.colorScheme.onPrimaryContainer
                        else
                            MaterialTheme.colorScheme.onErrorContainer
                    )

                    if (result.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        // Group into rows of 4
                        val rows = result.chunked(4)
                        rows.forEach { row ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                row.forEach { hour ->
                                    ElevatedCard(
                                        colors = CardDefaults.elevatedCardColors(
                                            containerColor = MaterialTheme.colorScheme.primary
                                        )
                                    ) {
                                        Text(
                                            text = "${hour}:00",
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Загалом ${result.size} підходящих годин",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                    } else {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Спробуйте розширити інтервал або перевірте обрані часові зони",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }
    }
}