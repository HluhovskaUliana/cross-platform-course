package com.hluhovska.lab1_test

import androidx.compose.runtime.Composable

@Composable
expect fun AppDialog(
    title: String,
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
)
