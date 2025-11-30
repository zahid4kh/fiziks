package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowRight
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import vm.CurrentViewModel
import vm.MainViewModel

@Composable
fun CalculateCurrent(
    viewModel: CurrentViewModel,
    uiState: CurrentViewModel.CurrentUiState
){
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            CalculateCurrentItem(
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
            CalculateCurrentItem(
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
            CalculateCurrentItem(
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