package com.rockers.celestique.data.remote

import retrofit2.converter.gson.GsonConverterFactory

import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory

object RetrofitInstance {

    private const val BASE_URL = "http://10.222.73.110:8080/"

    val api: AuthApi by lazy {
        Retrofit.Builder()

            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AuthApi::class.java)
    }

}
