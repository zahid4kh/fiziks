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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.dp
import ui.components.CalculateUnit
import vm.ResistanceViewModel

@Composable
fun CalculateResistance(
    viewModel: ResistanceViewModel,
    uiState: ResistanceViewModel.ResistanceUiState,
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
                    calculationMethod = "Calculate resistance with VOLTAGE & CURRENT",
                    inputUnit1 = "Voltage",
                    inputUnit2 = "Current",
                    outputUnit = "Resistance",
                    inputUnit1Value = uiState.voltage.toString(),
                    inputUnit2Value = uiState.current.toString(),
                    outputUnitValue = uiState.resistance.toString(),
                    onClearInputValue1 = { viewModel.clearVoltage() },
                    onClearInputValue2 = { viewModel.clearCurrent() },
                    onClearOutputValue = { viewModel.clearResistance() },
                    onInputValue1Change = { viewModel.onVoltageChanged(it) },
                    onInputValue2Change = { viewModel.onCurrentChanged(it) },
                    onCalculateOutputValue = { viewModel.calculateResistanceVI() }
                )
            }

            item {
                CalculateUnit(
                    calculationMethod = "Calculate resistance with VOLTAGE & POWER",
                    inputUnit1 = "Voltage",
                    inputUnit2 = "Power",
                    outputUnit = "Resistance",
                    inputUnit1Value = uiState.voltage.toString(),
                    inputUnit2Value = uiState.power.toString(),
                    outputUnitValue = uiState.resistance.toString(),
                    onClearInputValue1 = { viewModel.clearVoltage() },
                    onClearInputValue2 = { viewModel.clearPower() },
                    onClearOutputValue = { viewModel.clearResistance() },
                    onInputValue1Change = { viewModel.onVoltageChanged(it) },
                    onInputValue2Change = { viewModel.onPowerChanged(it) },
                    onCalculateOutputValue = { viewModel.calculateResistanceVP() }
                )
            }

            item {
                CalculateUnit(
                    calculationMethod = "Calculate resistance with POWER & CURRENT",
                    inputUnit1 = "Power",
                    inputUnit2 = "Current",
                    outputUnit = "Resistance",
                    inputUnit1Value = uiState.power.toString(),
                    inputUnit2Value = uiState.current.toString(),
                    outputUnitValue = uiState.resistance.toString(),
                    onClearInputValue1 = { viewModel.clearPower() },
                    onClearInputValue2 = { viewModel.clearCurrent() },
                    onClearOutputValue = { viewModel.clearResistance() },
                    onInputValue1Change = { viewModel.onPowerChanged(it) },
                    onInputValue2Change = { viewModel.onCurrentChanged(it) },
                    onCalculateOutputValue = { viewModel.calculateResistancePI() }
                )
            }
        }
    }
}