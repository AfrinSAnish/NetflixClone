package com.example.netflixclone.repository

import com.example.netflixclone.model.Movie
import com.example.netflixclone.network.RetrofitClient

class MovieRepository {

    private val api = RetrofitClient.api
    private val apiKey = RetrofitClient.API_KEY

    suspend fun getPopular(): Result<List<Movie>> {
        return try {
            Result.success(api.getPopular(apiKey).results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTopRated(): Result<List<Movie>> {
        return try {
            Result.success(api.getTopRated(apiKey).results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTrending(): Result<List<Movie>> {
        return try {
            Result.success(api.getTrending(apiKey).results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun searchMovies(query: String): Result<List<Movie>> {
        return try {
            Result.success(api.searchMovies(apiKey, query).results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTrailer(movieId: Int): Result<String?> {
        return try {
            val videos = api.getVideos(movieId, apiKey).results
            val trailer = videos.firstOrNull {
                it.site == "YouTube" && it.type == "Trailer"
            }
            Result.success(trailer?.key)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}