package com.hluhovska.lab1_test

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(onNavigate: (String) -> Unit) {
    val screens = listOf(
        "buttons" to "a. Buttons",
        "checkboxes" to "b. Checkboxes",
        "chips" to "c. Chips",
        "datepicker" to "d. Datepicker dialog",
        "dialog" to "e. Dialog",
        "divider" to "f. Divider",
        "progressbar" to "g. Progress bar",
        "radiobuttons" to "h. Radio buttons",
        "switch" to "i. Switch",
        "timepicker" to "j. Timepicker dialog"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        screens.forEach { (route, label) ->
            Button(
                onClick = { onNavigate(route) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(label, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}