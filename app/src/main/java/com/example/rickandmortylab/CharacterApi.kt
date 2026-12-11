package com.example.rickandmortylab

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class CharacterResponse(val info: Info, val results: List<Character>)
data class Info(val count: Int, val pages: Int, val next: String?, val prev: String?)
data class Character(
    val id: Int, val name: String, val status: String, val species: String,
    val type: String, val gender: String, val origin: Location, val location: Location,
    val image: String, val episode: List<String>, val url: String, val created: String
)
data class Location(val name: String, val url: String)

interface CharacterApi {
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): CharacterResponse
}

object RetrofitClient {
    val api: CharacterApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CharacterApi::class.java)
    }
}