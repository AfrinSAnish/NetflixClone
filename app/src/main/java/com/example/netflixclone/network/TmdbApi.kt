package com.example.netflixclone.network

import com.example.netflixclone.model.MovieResponse
import com.example.netflixclone.model.VideoResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi {

    @GET("movie/popular")
    suspend fun getPopular(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int = 1
    ): MovieResponse

    @GET("movie/top_rated")
    suspend fun getTopRated(
        @Query("api_key") apiKey: String
    ): MovieResponse

    @GET("trending/movie/week")
    suspend fun getTrending(
        @Query("api_key") apiKey: String
    ): MovieResponse

    @GET("search/movie")
    suspend fun searchMovies(
        @Query("api_key") apiKey: String,
        @Query("query") query: String
    ): MovieResponse

    @GET("movie/{id}/videos")
    suspend fun getVideos(
        @Path("id") movieId: Int,
        @Query("api_key") apiKey: String
    ): VideoResponse
}