package com.obie.weeksevenandeight0706012410007soal2.data.container

import com.google.gson.GsonBuilder
import com.obie.weeksevenandeight0706012410007soal2.data.interceptor.AuthInterceptor
import com.obie.weeksevenandeight0706012410007soal2.data.repository.ArtistServerRepositories
import com.obie.weeksevenandeight0706012410007soal2.data.service.ArtistServerService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ArtistServerContainer {
    companion object{
        val BASE_URL = " https://www.theaudiodb.com/api/v1/json/123/"
        var ACCESS_TOKEN = "123"
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(ACCESS_TOKEN))
        .build()

    private val retrofit =  Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
        .baseUrl(BASE_URL)
        .client(client)
        .build()

    private val retrofitService: ArtistServerService by lazy{
        retrofit.create(ArtistServerService::class.java)
    }

    val ArtistServerRepository : ArtistServerRepositories by lazy {
        ArtistServerRepositories(retrofitService)
    }
}