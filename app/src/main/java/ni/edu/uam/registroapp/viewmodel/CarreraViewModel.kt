package ni.edu.uam.registroapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ni.edu.uam.registroapp.data.model.model.Carrera
import ni.edu.uam.registroapp.data.model.remote.RetrofitClient
import retrofit2.Retrofit

sealed class UiState {
    object Loading : UiState()
    data class Success(val data: List<Carrera>) : UiState()
    data class Error(val message: String) : UiState()
}

class CarreraViewModel: ViewModel(){
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        cargarCarreras()
    }

    private fun cargarCarreras() {
        viewModelScope.launch {
            try {
                val lista = RetrofitClient.api.listar()
                _uiState.value = UiState.Success(lista)
            } catch (e: Exception) {
                _uiState.value = UiState.Error("No se pudo conectar al servidor")
            }
        }
    }


}