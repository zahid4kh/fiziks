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
import theme.AppTheme
import vm.CurrentViewModel


@Composable
@Preview
fun App(
    viewModel: CurrentViewModel,
    mainViewModel: MainViewModel
) {
    val currentUiState by viewModel.currentUiState.collectAsState()
    val uiState by mainViewModel.uiState.collectAsState()
    AppTheme(darkTheme = uiState.darkMode) {
        Scaffold(
            topBar = {}
        ){ innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ){
                CalculateCurrent(viewModel, currentUiState)
            }
        }
    }
}


