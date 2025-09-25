package com.example.corrutinasg8_2026_1.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {

    //var resultSate by mutableStateOf("en espera")

    var countTime by mutableStateOf(0)
    var countTime2 by mutableStateOf(0)

    private var oneCount by mutableStateOf(false)
    private var contadorJob: kotlinx.coroutines.Job? = null

    fun fetchData() {

        if (contadorJob != null) return
        contadorJob = viewModelScope.launch {
            count1()
            count2()
            contadorJob = null
        }
}
    private suspend fun count1() {
        while (countTime < 5) {  // continúa desde el valor actual
            delay(1000)
            countTime++
        }
    }

    private suspend fun count2() {
        while (countTime2 < 10) { // continúa desde el valor actual
            delay(1000)
            countTime2++
        }
    }

        fun reinicio() {
        contadorJob?.cancel()  // cancela la coroutine si está corriendo
        contadorJob = null
        countTime = 0
        countTime2=0
    }
    fun detener() {

        contadorJob?.cancel()  // cancela la coroutine si está corriendo
        contadorJob = null
    }
}
