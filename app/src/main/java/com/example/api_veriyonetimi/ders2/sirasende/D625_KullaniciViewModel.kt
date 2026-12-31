package com.example.api_veriyonetimi.ders2.sirasende

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api_veriyonetimi.ders2.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class D625_KullaniciViewModel : ViewModel() {

    private val _kullanici = MutableStateFlow<D625_KullaniciModel?>(null)
    val kullanici: StateFlow<D625_KullaniciModel?> = _kullanici.asStateFlow()

    private val _yukleniyorMu = MutableStateFlow(false)
    val yukleniyorMu: StateFlow<Boolean> = _yukleniyorMu.asStateFlow()

    fun kullaniciyiGetir() {
        viewModelScope.launch {
            _yukleniyorMu.value = false

            val gelenKullanici = D625_KullaniciRetrofitClient.apiService.kullaniciGetir()
            _kullanici.value = gelenKullanici

            _yukleniyorMu.value = false

        }

    }

}
