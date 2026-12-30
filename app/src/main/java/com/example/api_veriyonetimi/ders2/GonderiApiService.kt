package com.example.api_veriyonetimi.ders2

import retrofit2.http.GET

interface GonderiApiService {
    @GET("posts/1")
    suspend fun tekGonderiGetir(): GonderiModel

}