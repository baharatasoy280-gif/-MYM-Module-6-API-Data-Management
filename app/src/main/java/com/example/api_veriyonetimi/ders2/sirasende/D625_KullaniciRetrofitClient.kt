package com.example.api_veriyonetimi.ders2.sirasende

import com.example.api_veriyonetimi.ders2.GonderiApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object D625_KullaniciRetrofitClient {

        private const val BASE_URL = "https://jsonplaceholder.typicode.com/"


        private val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        private val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        val apiService: D625_KullaniciApiService by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(D625_KullaniciApiService::class.java)

        }


    }
