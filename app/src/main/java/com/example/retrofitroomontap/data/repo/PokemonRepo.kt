package com.example.retrofitroomontap.data.repo

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.retrofitroomontap.data.PokemonDatabase
import com.example.retrofitroomontap.data.PokemonRemoteMediator
import com.example.retrofitroomontap.data.api.PokemonApi
import com.example.retrofitroomontap.data.dao.PokemonDao
import com.example.retrofitroomontap.data.dao.RemoteKeyDao
import com.example.retrofitroomontap.data.model.PokemonEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PokemonRepo @Inject constructor(
    private val pokemonApi: PokemonApi,
    private val pokemonDatabase: PokemonDatabase
) {
    @OptIn(ExperimentalPagingApi::class)
    fun getPokemonStream() : Flow<PagingData<PokemonEntity>>{
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 10,
                enablePlaceholders = false,
                initialLoadSize = 20
            ),
            remoteMediator = PokemonRemoteMediator(
                pokemonApi,
                pokemonDatabase
            ),
            pagingSourceFactory = {
                pokemonDatabase.pokemonDao().getPokemonPagingSource()
            }
        ).flow
    }
}