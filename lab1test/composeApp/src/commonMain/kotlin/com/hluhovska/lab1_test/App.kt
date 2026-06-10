package com.hluhovska.lab1_test

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hluhovska.lab1_test.theme.AppTheme

@Composable
@Preview
fun App() {
    AppTheme {
        Surface(modifier = Modifier.fillMaxSize()) {

            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "main") {

                composable("main") {
                    MainScreen(onNavigate = { route ->
                        navController.navigate(route)
                    })
                }

                composable("buttons") { ButtonsScreen() }

                composable("checkboxes") { CheckboxesScreen() }

                composable("chips") { ChipsScreen() }

                composable("datepicker") { DatepickerScreen() }

                composable("dialog") { DialogScreen() }

                composable("divider") { DividerScreen() }

                composable("progressbar") { ProgressBarScreen() }

                composable("radiobuttons") { RadioButtonsScreen() }

                composable("switch") { SwitchScreen() }

                composable("timepicker") { TimepickerScreen() }
            }
        }
    }
}