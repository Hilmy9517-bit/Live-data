package com.example.livedata

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SecondViewModel : ViewModel() {
    private val _number = MutableLiveData<Int>()
    val number: LiveData<Int> get() = _number

    init {
        _number.value = 0
    }

    fun incrementNumber() {
        _number.value = _number.value?.plus(1)
    }
}