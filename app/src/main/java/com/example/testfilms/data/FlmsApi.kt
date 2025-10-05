package com.example.testfilms.data
import retrofit2.http.GET
interface FlmsApi {
    @GET("films.json")
    suspend fun getFilms(): FilmsResponse
}