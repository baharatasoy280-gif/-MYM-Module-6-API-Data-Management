package com.example.api_veriyonetimi.ders2.sirasende

import retrofit2.http.GET

interface D625_KullaniciApiService {
    @GET("users/1")
    suspend fun kullaniciGetir(): D625_KullaniciModel


}