package com.example.geminisimilarity.network

import com.example.geminisimilarity.data.EmbedRequest
import com.example.geminisimilarity.data.EmbedResponse
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query

interface GeminiApi {

    @POST("v1beta/models/gemini-embedding-001:embedContent")
    suspend fun getEmbedding(
        @Query("key") apiKey: String,
        @Body request: EmbedRequest
    ): EmbedResponse
}
