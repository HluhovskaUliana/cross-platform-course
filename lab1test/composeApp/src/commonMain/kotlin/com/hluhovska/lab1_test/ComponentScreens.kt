package com.hluhovska.lab1_test

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun ButtonsScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Button(onClick = {}) { Text("Filled Button") }
        Spacer(modifier = Modifier.height(8.dp))
        ElevatedButton(onClick = {}) { Text("Elevated Button") }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = {}) { Text("Outlined Button") }
    }
}


@Composable
fun CheckboxesScreen() {
    var checkedState by remember { mutableStateOf(false) }
    Row(modifier = Modifier.fillMaxSize().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
        Checkbox(checked = checkedState, onCheckedChange = { checkedState = it })
        Text("Чотко", style = MaterialTheme.typography.bodyLarge)
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChipsScreen() {
    Row(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        InputChip(selected = true, onClick = {}, label = { Text("Kotlin") })
        SuggestionChip(onClick = {}, label = { Text("Compose") })
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatepickerScreen() {
    val datePickerState = rememberDatePickerState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        DatePicker(state = datePickerState)
    }
}


@Composable
fun DialogScreen() {
    var showDialog by remember { mutableStateOf(true) }
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Повідомлення") },
            text = { Text("БАРСЕЛОНА ГРАН ПРІ ЧЕКАЄ!!!!!!! ГАЗ") },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) { Text("ОК") }
            }
        )
    }
}


@Composable
fun DividerScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
        Text("Текст зверху розділювача", style = MaterialTheme.typography.bodyLarge)
        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), thickness = 2.dp, color = MaterialTheme.colorScheme.primary)
        Text("Текст знизу розділювача", style = MaterialTheme.typography.bodyLarge)
    }
}


@Composable
fun ProgressBarScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        CircularProgressIndicator()
        Spacer(modifier = Modifier.height(16.dp))
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
    }
}


@Composable
fun RadioButtonsScreen() {
    val radioOptions = listOf("Варіант А", "Варіант Б", "Варіант В")
    val (selectedOption, onOptionSelected) = remember { mutableStateOf(radioOptions[0]) }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
        radioOptions.forEach { text ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                RadioButton(selected = (text == selectedOption), onClick = { onOptionSelected(text) })
                Text(text = text, modifier = Modifier.padding(start = 16.dp))
            }
        }
    }
}


@Composable
fun SwitchScreen() {
    var checked by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Switch(checked = checked, onCheckedChange = { checked = it })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimepickerScreen() {
    val timePickerState = rememberTimePickerState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        TimePicker(state = timePickerState)
    }
}