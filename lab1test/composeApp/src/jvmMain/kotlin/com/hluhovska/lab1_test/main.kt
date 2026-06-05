package com.hluhovska.lab1_test

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyShortcut
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.*
import com.hluhovska.lab1_test.AppTheme.AppTheme

fun main() = application {
    var isAboutWindowOpen by remember { mutableStateOf(false) }

    Window(
        onCloseRequest = ::exitApplication,
        title = "",
        state = rememberWindowState(size = DpSize(800.dp, 640.dp))
    ) {
        MenuBar {
            Menu("Файл", mnemonic = 'Ф') {
                Item(
                    text = "Про програму",
                    onClick = { isAboutWindowOpen = true },
                    shortcut = KeyShortcut(Key.I, ctrl = true)
                )
                Separator()
                Item(
                    text = "Вийти",
                    onClick = ::exitApplication,
                    shortcut = KeyShortcut(Key.Q, ctrl = true)
                )
            }
            Menu("Довідка", mnemonic = 'Д') {
                Item(
                    text = "Відкрити вікно 'Про програму'",
                    onClick = { isAboutWindowOpen = true },
                    shortcut = KeyShortcut(Key.F1)
                )
            }
        }

        App()
    }

    if (isAboutWindowOpen) {
        Window(
            onCloseRequest = { isAboutWindowOpen = false },
            title = "Про програму",
            state = rememberWindowState(size = DpSize(420.dp, 320.dp)),
            resizable = false,
            alwaysOnTop = true
        ) {
            AppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Spacer(Modifier.height(12.dp))
                        HorizontalDivider()
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Лабораторна робота №5",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Desktop",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Hluhovska Uliana",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                        Spacer(Modifier.height(24.dp))
                        Button(onClick = { isAboutWindowOpen = false }) {
                            Text("Закрити")
                        }
                    }
                }
            }
        }
    }
}