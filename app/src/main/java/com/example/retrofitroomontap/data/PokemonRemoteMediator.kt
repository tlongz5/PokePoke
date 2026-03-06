package com.example.retrofitroomontap.data

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LOGGER
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.retrofitroomontap.data.api.PokemonApi
import com.example.retrofitroomontap.data.dao.RemoteKeyDao
import com.example.retrofitroomontap.data.model.PokemonEntity
import com.example.retrofitroomontap.data.model.PokemonRemoteKey
import com.example.retrofitroomontap.utils.toEntity
import kotlin.collections.map

@OptIn(ExperimentalPagingApi::class)
class PokemonRemoteMediator(
    private val pokemonApi: PokemonApi,
    private val pokemonDatabase: PokemonDatabase
): RemoteMediator<Int, PokemonEntity>() {
    private val pokemonDao = pokemonDatabase.pokemonDao()
    private val remoteKeyDao = pokemonDatabase.remoteKeyDao()

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, PokemonEntity>
    ): MediatorResult {
        return try{
            Log.d("Paging","1")
            val urlToFetch = when(loadType){
                LoadType.REFRESH -> null
                LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
                LoadType.APPEND -> {
                    Log.d("Paging","2")
                    val remoteKey = getRemoteKey(state)
                    val nextUrl = remoteKey?.nextKey?: return MediatorResult.Success(endOfPaginationReached = remoteKey!=null)
                    Log.d("Paging","3")
                    nextUrl
                }
            }

            val response = if(urlToFetch==null) pokemonApi.getFirstPage() else pokemonApi.getNextPage(urlToFetch)
            Log.d("Paging","4")
            val pokemonResponse = response.body()
            val pokemonEntityList = (pokemonResponse?.results?:emptyList()).map { pokemon -> pokemon.toEntity() }

            pokemonDatabase.withTransaction {
                Log.d("Paging","5")
                if(loadType == LoadType.REFRESH){
                    remoteKeyDao.clearAll()
                    pokemonDao.clearAll()
                }

                val keys = pokemonEntityList.map { pokemonEntity ->
                    PokemonRemoteKey(
                        id = pokemonEntity.id,
                        prevKey = pokemonResponse?.previous,
                        nextKey = pokemonResponse?.next
                    )
                }
                Log.d("Paging","6")
                remoteKeyDao.insertAll(keys)
                pokemonDao.insertAll(pokemonEntityList)
                Log.d("Paging","7")
            }
            MediatorResult.Success(endOfPaginationReached = pokemonResponse?.next == null)
        }catch (e: Exception){
            Log.d("Paging","${e.message}")
            MediatorResult.Error(e)
        }
    }

    private suspend fun getRemoteKey(state: PagingState<Int, PokemonEntity>): PokemonRemoteKey? {
        return state.pages.lastOrNull { it.data.isNotEmpty() }?.data?.lastOrNull()?.let { pokemonEntity ->
            remoteKeyDao.getRemoteKeyId(pokemonEntity.id)
        }
    }
}