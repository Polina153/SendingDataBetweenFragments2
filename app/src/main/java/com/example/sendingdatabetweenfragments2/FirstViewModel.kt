package com.example.sendingdatabetweenfragments2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class FirstViewModel : ViewModel() {

    private val _validationState = MutableLiveData<ValidationState>()
    val validationState: LiveData<ValidationState> = _validationState

    /**
     * Validates the input text.
     * @param inputText The text to validate.
     * @return true if the text is valid, false otherwise.
     */
    fun validateInput(inputText: String): Boolean {
        return if (inputText.isNotBlank()) {
            _validationState.value = ValidationState.VALID
            true
        } else {
            _validationState.value = ValidationState.EMPTY
            false
        }
    }

    enum class ValidationState {
        VALID,
        EMPTY
    }
}