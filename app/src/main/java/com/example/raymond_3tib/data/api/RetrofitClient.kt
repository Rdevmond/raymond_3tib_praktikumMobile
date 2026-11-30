package com.example.raymond_3tib.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // GANTI dengan Project URL dan publishable key milik project latihan.
// Jangan gunakan secret key / service_role key pada aplikasi Android.
    const val BASE_URL = "https://rgukjsqqyjnthzgcevca.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_3_p09J7p9G-Aigcl4TJonw_xYosyggu"
    val service: BukuApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BukuApiService::class.java)
    }
}