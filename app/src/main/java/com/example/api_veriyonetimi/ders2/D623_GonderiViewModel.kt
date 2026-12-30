package com.example.api_veriyonetimi.ders2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GonderiViewModel : ViewModel() {

    private val _gonderi = MutableStateFlow<GonderiModel?>(null)
    val gonderi: StateFlow<GonderiModel?> = _gonderi.asStateFlow()

    private val _yukleniyorMu = MutableStateFlow(false)
    val yukleniyorMu: StateFlow<Boolean> = _yukleniyorMu.asStateFlow()

    fun veriyiCek() {
        viewModelScope.launch {
            _yukleniyorMu.value = false

            val gelenVeri = RetrofitClient.apiService.tekGonderiGetir()
            _gonderi.value = gelenVeri

            _yukleniyorMu.value = false

        }
    }


}