package ui

import vm.MainViewModel
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import moe.tlaster.precompose.PreComposeApp
import moe.tlaster.precompose.navigation.NavHost
import moe.tlaster.precompose.navigation.rememberNavigator
import moe.tlaster.precompose.navigation.transition.NavTransition
import theme.AppTheme
import ui.screens.CalculateCurrent
import ui.screens.CalculatePower
import ui.screens.CalculateResistance
import ui.screens.HomeScreen
import vm.CurrentViewModel


@Composable
@Preview
fun App(
    viewModel: CurrentViewModel,
    mainViewModel: MainViewModel
) {
    val currentUiState by viewModel.currentUiState.collectAsState()
    val uiState by mainViewModel.uiState.collectAsState()
    PreComposeApp {
        AppTheme(darkTheme = uiState.darkMode) {
            val navigator = rememberNavigator()
            Scaffold(
                topBar = {}
            ){ innerPadding ->
                NavHost(
                    navigator = navigator,
                    navTransition = NavTransition(),
                    initialRoute = "/home",
                    modifier = Modifier.padding(innerPadding)
                ){
                    scene("/home") {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ){
                            HomeScreen(
                                onNavigateToCurrent = { navigator.navigate("/current") },
                                onNavigateToVoltage = { navigator.navigate("/voltage") },
                                onNavigateToPower = { navigator.navigate("/power") },
                                onNavigateToResistance = { navigator.navigate("/resistance") }
                            )
                        }
                    }

                    scene("/current") {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ){
                            CalculateCurrent(
                                viewModel, currentUiState
                            )
                        }
                    }

                    scene("/power") {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ){
                            CalculatePower()
                        }
                    }

                    scene("/resistance") {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ){
                            CalculateResistance()
                        }
                    }
                }
            }
        }
    }
}


