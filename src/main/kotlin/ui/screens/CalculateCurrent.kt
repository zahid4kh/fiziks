package ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.dp
import ui.components.CalculateUnit
import vm.CurrentViewModel

@Composable
fun CalculateCurrent(
    viewModel: CurrentViewModel,
    uiState: CurrentViewModel.CurrentUiState,
    onNavigateBackHome: () -> Unit
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = { onNavigateBackHome() },
                modifier = Modifier.pointerHoverIcon(PointerIcon.Hand)
            ){
                Icon(
                    imageVector = Icons.Default.ArrowBackIosNew,
                    contentDescription = null
                )
            }
        }


        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                CalculateUnit(
                    calculationMethod = "Calculate current with VOLTAGE & RESISTANCE",
                    inputUnit1 = "Voltage",
                    inputUnit2 = "Resistance",
                    outputUnit = "Current",
                    inputUnit1Value = uiState.voltage.toString(),
                    inputUnit2Value = uiState.resistance.toString(),
                    outputUnitValue = uiState.current.toString(),
                    onClearInputValue1 = { viewModel.clearVoltage() },
                    onClearInputValue2 = { viewModel.clearResistance() },
                    onClearOutputValue = { viewModel.clearCurrent() },
                    onInputValue1Change = { viewModel.onVoltageChanged(it) },
                    onInputValue2Change = { viewModel.onResistanceChanged(it) },
                    onCalculateOutputValue = { viewModel.calculateCurrentVR() }
                )
            }

            item {
                CalculateUnit(
                    calculationMethod = "Calculate current with POWER & VOLTAGE",
                    inputUnit1 = "Power",
                    inputUnit2 = "Voltage",
                    outputUnit = "Current",
                    inputUnit1Value = uiState.power.toString(),
                    inputUnit2Value = uiState.voltage.toString(),
                    outputUnitValue = uiState.current.toString(),
                    onClearInputValue1 = { viewModel.clearPower() },
                    onClearInputValue2 = { viewModel.clearVoltage() },
                    onClearOutputValue = { viewModel.clearCurrent() },
                    onInputValue1Change = { viewModel.onPowerChanged(it) },
                    onInputValue2Change = { viewModel.onVoltageChanged(it) },
                    onCalculateOutputValue = { viewModel.calculateCurrentPV() }
                )
            }

            item {
                CalculateUnit(
                    calculationMethod = "Calculate current with POWER & RESISTANCE",
                    inputUnit1 = "Power",
                    inputUnit2 = "Resistance",
                    outputUnit = "Current",
                    inputUnit1Value = uiState.power.toString(),
                    inputUnit2Value = uiState.resistance.toString(),
                    outputUnitValue = uiState.current.toString(),
                    onClearInputValue1 = { viewModel.clearPower() },
                    onClearInputValue2 = { viewModel.clearResistance() },
                    onClearOutputValue = { viewModel.clearCurrent() },
                    onInputValue1Change = { viewModel.onPowerChanged(it) },
                    onInputValue2Change = { viewModel.onResistanceChanged(it) },
                    onCalculateOutputValue = { viewModel.calculateCurrentPR() }
                )
            }
        }
    }


}