package vm

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.sqrt

class CurrentViewModel: ViewModel() {
    private val _currentUiState = MutableStateFlow(CurrentUiState())
    val currentUiState: StateFlow<CurrentUiState> = _currentUiState.asStateFlow()


    fun calculateCurrentVR(){
        if(_currentUiState.value.resistance == 0f){
            println("Cannot calculate because resistance is zero")
            return
        }else{
            val current = _currentUiState.value.voltage / _currentUiState.value.resistance
            _currentUiState.update { it.copy(current = current) }
        }
    }

    fun calculateCurrentPV(){
        if(_currentUiState.value.voltage == 0f){
            println("Cannot calculate because voltage is zero")
            return
        }else{
            val current = _currentUiState.value.power / _currentUiState.value.voltage
            _currentUiState.update { it.copy(current = current) }
        }
    }

    fun calculateCurrentPR(){
        if(_currentUiState.value.resistance == 0f){
            println("Cannot calculate because resistance is zero")
            return
        }else{
            val current = sqrt(_currentUiState.value.power / _currentUiState.value.resistance)
            _currentUiState.update { it.copy(current = current) }
        }
    }

    fun onVoltageChanged(v: String){
        _currentUiState.update { it.copy(voltage = v.toFloat()) }
    }

    fun onResistanceChanged(r: String){
        _currentUiState.update { it.copy(resistance = r.toFloat()) }
    }

    fun onPowerChanged(p: String){
        _currentUiState.update { it.copy(power = p.toFloat()) }
    }

    fun clearVoltage(){
        _currentUiState.update { it.copy(voltage = 0f) }
    }

    fun clearPower(){
        _currentUiState.update { it.copy(power = 0f) }
    }

    fun clearResistance(){
        _currentUiState.update { it.copy(resistance = 0f) }
    }

    fun clearCurrent(){
        _currentUiState.update { it.copy(current = 0f) }
    }
    
    data class CurrentUiState(
        val voltage: Float = 0f,
        val resistance: Float = 0f,
        val current: Float = 0f,
        val power: Float = 0f
    )
}