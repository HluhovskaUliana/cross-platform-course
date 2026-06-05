package com.hluhovska.lab1_test.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hluhovska.lab1_test.AppDialog
import com.hluhovska.lab1_test.TimeZoneHelper

@Composable
fun TimezoneDialog(
    timeZoneHelper: TimeZoneHelper,
    onDismiss: () -> Unit,
    onZoneSelected: (String) -> Unit
) {
    val allZones = remember { timeZoneHelper.getTimeZoneStrings() }
    var searchQuery by remember { mutableStateOf("") }
    val filteredZones = remember(searchQuery) {
        if (searchQuery.isEmpty()) allZones
        else allZones.filter { it.contains(searchQuery, ignoreCase = true) }
    }

    AppDialog(
        title = "Оберіть часову зону",
        onDismiss = onDismiss
    ) {
        Spacer(Modifier.height(8.dp))

        // Zones list
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        ) {
            items(filteredZones) { zone ->
                Text(
                    text = zone,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onZoneSelected(zone) }
                        .padding(vertical = 12.dp, horizontal = 8.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
            }
        }

        Spacer(Modifier.height(8.dp))

        // Cancel button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onDismiss) {
                Text("Скасувати")
            }
        }
    }
}