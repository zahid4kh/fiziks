package vm

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.sqrt

class MainViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun calculateCurrentVR(){
        if(_uiState.value.resistance == 0f){
            println("Cannot calculate because resistance is zero")
            return
        }else{
            val current = _uiState.value.voltage / _uiState.value.resistance
            _uiState.update { it.copy(current = current) }
        }
    }

    fun calculateCurrentPV(){
        if(_uiState.value.voltage == 0f){
            println("Cannot calculate because voltage is zero")
            return
        }else{
            val current = _uiState.value.power / _uiState.value.voltage
            _uiState.update { it.copy(current = current) }
        }
    }

    fun calculateCurrentPR(){
        if(_uiState.value.resistance == 0f){
            println("Cannot calculate because resistance is zero")
            return
        }else{
            val current = sqrt(_uiState.value.power / _uiState.value.resistance)
            _uiState.update { it.copy(current = current) }
        }
    }

    fun onVoltageChanged(v: String){
        _uiState.update { it.copy(voltage = v.toFloat()) }
    }

    fun onResistanceChanged(r: String){
        _uiState.update { it.copy(resistance = r.toFloat()) }
    }

    fun onPowerChanged(p: String){
        _uiState.update { it.copy(power = p.toFloat()) }
    }

    fun clearVoltage(){
        _uiState.update { it.copy(voltage = 0f) }
    }

    fun clearPower(){
        _uiState.update { it.copy(power = 0f) }
    }

    fun clearResistance(){
        _uiState.update { it.copy(resistance = 0f) }
    }

    fun clearCurrent(){
        _uiState.update { it.copy(current = 0f) }
    }

    data class UiState(
        val darkMode: Boolean = false,
        val voltage: Float = 0f,
        val resistance: Float = 0f,
        val current: Float = 0f,
        val power: Float = 0f
    )
}