package com.example.netflixclone.model

import com.google.gson.annotations.SerializedName

data class VideoResponse(
    val results: List<Video>
)

data class Video(
    val key: String,
    val site: String,
    val type: String
)