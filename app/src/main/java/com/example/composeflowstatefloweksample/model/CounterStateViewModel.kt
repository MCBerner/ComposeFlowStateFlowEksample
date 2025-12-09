package com.example.composeflowstatefloweksample.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CounterStateViewModel: ViewModel() {
    var counterState by mutableStateOf(0)
    fun incrementCounter(){
        counterState++
    }
    fun decrementCounter(){
        counterState--
    }
    fun resetCounter(){
        counterState = 0
    }
}