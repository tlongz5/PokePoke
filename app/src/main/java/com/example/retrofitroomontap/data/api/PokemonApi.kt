package com.example.retrofitroomontap.data.api

import com.example.retrofitroomontap.data.model.PokemonResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Url

interface PokemonApi {
    @GET("pokemon")
    suspend fun getFirstPage(): Response<PokemonResponse>

    @GET
    suspend fun getNextPage(@Url url: String): Response<PokemonResponse>

}