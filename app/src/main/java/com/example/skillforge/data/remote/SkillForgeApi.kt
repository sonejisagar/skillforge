package com.example.skillforge.data.remote

import retrofit2.http.GET

interface SkillForgeApi {
    @GET("data.json")
    suspend fun getFullData(): RootResponse

    companion object {
        const val BASE_URL = "https://raw.githubusercontent.com/android-assesment/notes/refs/heads/main/"
    }
}
