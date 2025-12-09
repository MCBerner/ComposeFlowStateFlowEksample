package com.example.composeflowstatefloweksample.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CounterFlowViewModel: ViewModel() {
    fun startCounter(i: Int): Flow<Int> = flow{
        repeat(10) {
            delay(1000)
            emit(i + it)
        }
    }
    fun triggerCustomFlow(): Flow<String> = flow {
        emit("Start...")
        delay(1000)
        emit("Waiting...")
        delay(1000)
        emit("Done")
    }
}