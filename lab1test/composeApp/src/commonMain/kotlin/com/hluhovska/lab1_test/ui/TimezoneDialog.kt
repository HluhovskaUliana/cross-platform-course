package com.hluhovska.lab1_test.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hluhovska.lab1_test.TimeZoneHelper

@Composable
fun TimezoneDialog(
    timeZoneHelper: TimeZoneHelper,
    onDismiss: () -> Unit,
    onZoneSelected: (String) -> Unit
) {
    // Отримуємо список усіх зон з твого хелпера (наприклад, через getZoneList())
    val allZones = remember { timeZoneHelper.getTimeZoneStrings() }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Оберіть часову зону") },
        text = {
            LazyColumn(modifier = Modifier.height(280.dp)) {
                items(allZones) { zone ->
                    Text(
                        text = zone,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onZoneSelected(zone) }
                            .padding(vertical = 12.dp, horizontal = 8.dp)
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Скасувати") }
        }
    )
}