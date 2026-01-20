package com.example.sendingdatabetweenfragments2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SecondViewModel : ViewModel() {
    private val _receivedData = MutableLiveData<String>()
    val receivedData: LiveData<String> = _receivedData

    fun updateData(data: String) {
        _receivedData.value = data
    }
}