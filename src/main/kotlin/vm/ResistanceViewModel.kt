package vm

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.pow

class ResistanceViewModel: ViewModel() {
    private val _resistanceUiState = MutableStateFlow(ResistanceUiState())
    val resistanceUiState: StateFlow<ResistanceUiState> = _resistanceUiState.asStateFlow()


    fun calculateResistanceVI(){
        if(_resistanceUiState.value.current == 0f){
            println("Cannot calculate because current is zero")
            return
        }else{
            val resistance = _resistanceUiState.value.voltage / _resistanceUiState.value.current
            _resistanceUiState.update { it.copy(resistance = resistance) }
        }
    }

    fun calculateResistanceVP(){
        if(_resistanceUiState.value.power == 0f){
            println("Cannot calculate because power is zero")
            return
        }else{
            val resistance = (_resistanceUiState.value.voltage.pow(2)) / _resistanceUiState.value.power
            _resistanceUiState.update { it.copy(resistance = resistance) }
        }
    }

    fun calculateResistancePI(){
        if(_resistanceUiState.value.current == 0f){
            println("Cannot calculate because current is zero")
            return
        }else{
            val resistance = _resistanceUiState.value.power / _resistanceUiState.value.current.pow(2)
            _resistanceUiState.update { it.copy(resistance = resistance) }
        }
    }

    fun onVoltageChanged(v: String){
        _resistanceUiState.update { it.copy(voltage = v.toFloat()) }
    }

    fun onResistanceChanged(r: String){
        _resistanceUiState.update { it.copy(resistance = r.toFloat()) }
    }

    fun onPowerChanged(p: String){
        _resistanceUiState.update { it.copy(power = p.toFloat()) }
    }

    fun clearVoltage(){
        _resistanceUiState.update { it.copy(voltage = 0f) }
    }

    fun clearPower(){
        _resistanceUiState.update { it.copy(power = 0f) }
    }

    fun clearResistance(){
        _resistanceUiState.update { it.copy(resistance = 0f) }
    }

    fun clearCurrent(){
        _resistanceUiState.update { it.copy(current = 0f) }
    }
    
    data class ResistanceUiState(
        val voltage: Float = 0f,
        val resistance: Float = 0f,
        val current: Float = 0f,
        val power: Float = 0f
    )
}