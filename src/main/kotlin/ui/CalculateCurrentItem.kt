package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CalculateCurrentItem(
    calculationMethod: String,
    inputUnit1: String,
    inputUnit2: String,
    outputUnit: String,
    inputUnit1Value: String,
    inputUnit2Value: String,
    outputUnitValue: String,
    onClearInputValue1: () -> Unit,
    onClearInputValue2: () -> Unit,
    onClearOutputValue: () -> Unit,
    onInputValue1Change: (String) -> Unit,
    onInputValue2Change: (String) -> Unit,
    onCalculateOutputValue: () -> Unit
){
    Card{
        Column(
            modifier = Modifier.padding(10.dp),
        ) {
            Text(
                text = calculationMethod,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Column {
                        Text(
                            text = inputUnit1
                        )
                        OutlinedTextField(
                            value = inputUnit1Value,
                            onValueChange = { onInputValue1Change(it) },
                            shape = MaterialTheme.shapes.medium,
                            trailingIcon = {
                                TextButton(
                                    onClick = { onClearInputValue1() },
                                    modifier = Modifier.pointerHoverIcon(PointerIcon.Hand)
                                ){
                                    Text(
                                        text = "Clear",
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        )
                    }


                    Column {
                        Text(
                            text = inputUnit2
                        )
                        OutlinedTextField(
                            value = inputUnit2Value,
                            onValueChange = { onInputValue2Change(it) },
                            shape = MaterialTheme.shapes.medium,
                            trailingIcon = {
                                TextButton(
                                    onClick = { onClearInputValue2() },
                                    modifier = Modifier.pointerHoverIcon(PointerIcon.Hand)
                                ){
                                    Text(
                                        text = "Clear",
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        )
                    }
                }

                IconButton(
                    onClick = { onCalculateOutputValue() },
                    modifier = Modifier.pointerHoverIcon(PointerIcon.Hand)
                ){
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null
                    )
                }


                Column {
                    Text(
                        text = outputUnit
                    )
                    OutlinedTextField(
                        value = outputUnitValue,
                        onValueChange = {},
                        shape = MaterialTheme.shapes.medium,
                        readOnly = true,
                        trailingIcon = {
                            TextButton(
                                onClick = { onClearOutputValue() },
                                modifier = Modifier.pointerHoverIcon(PointerIcon.Hand)
                            ){
                                Text(
                                    text = "Clear",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    )
                }
            }

        }
    }
}