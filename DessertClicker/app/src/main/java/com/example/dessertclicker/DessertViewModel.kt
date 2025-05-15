package com.example.dessertclicker

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.DessertUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DessertViewModel : ViewModel() {
    private val _dessertUiState = MutableStateFlow(
        DessertUiState(
            currentDessertImageId = Datasource.dessertList[0].imageId,
            currentDessertPrice = Datasource.dessertList[0].price
        )
    )
    val dessertUiState: StateFlow<DessertUiState> = _dessertUiState.asStateFlow()

    fun onDessertClicked() {
        _dessertUiState.update { currentUiState ->
            val dessertsSold = currentUiState.dessertsSold + 1
            val nextDessertIndex = determineDessertIndex(dessertsSold)

            currentUiState.copy(
                currentDessertIndex = nextDessertIndex,
                revenue = currentUiState.revenue + currentUiState.currentDessertPrice,
                dessertsSold = dessertsSold,
                currentDessertImageId = Datasource.dessertList[nextDessertIndex].imageId,
                currentDessertPrice = Datasource.dessertList[nextDessertIndex].price
            )
        }
    }

    private fun determineDessertIndex(dessertsSold: Int): Int {
        var dessertIndex = 0
        for (index in Datasource.dessertList.indices) {
            if (dessertsSold >= Datasource.dessertList[index].startProductionAmount) {
                dessertIndex = index
            } else {
                break
            }
        }
        return dessertIndex
    }
}
