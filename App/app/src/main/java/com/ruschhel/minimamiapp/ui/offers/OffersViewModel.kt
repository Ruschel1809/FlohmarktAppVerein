package com.ruschhel.minimamiapp.ui.offers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ruschhel.minimamiapp.data.FakeOffersRepository
import com.ruschhel.minimamiapp.data.NetworkOffersRepository
import com.ruschhel.minimamiapp.data.OffersRepository
import com.ruschhel.minimamiapp.model.Offer
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue



data class OffersUiState(
    val isLoading: Boolean = false,
    val offers: List<Offer> = emptyList(),
    val errorMessage: String? = null
)

class OffersViewModel(
    private val repository: OffersRepository = NetworkOffersRepository() //zum offline testen: FakeOffersRepository()
) : ViewModel() {

    var uiState by mutableStateOf(OffersUiState())
        private set

    init {
        loadOffers()
    }

    fun loadOffers() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                val result = repository.getOffers()
                uiState = uiState.copy(
                    isLoading = false,
                    offers = result,
                    errorMessage = null
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = "Fehler beim Laden der Angebote: ${e.localizedMessage ?: e.toString()}"
                )
            }
        }
    }
}
