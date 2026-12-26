
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class QuoteViewModel : ViewModel() {

    private val repository = QuoteRepository()

    var quote by mutableStateOf<Quote?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun fetchQuote() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            val result = repository.getRandomQuote()

            if (result != null) {
                quote = result
            } else {
                errorMessage = "Unable to load motivation. Please try again."
            }

            isLoading = false
        }
    }
}
