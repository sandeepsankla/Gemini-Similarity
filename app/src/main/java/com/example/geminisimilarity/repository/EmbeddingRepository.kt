package com.example.geminisimilarity.repository

import com.example.geminisimilarity.data.ContentBody
import com.example.geminisimilarity.data.EmbedRequest
import com.example.geminisimilarity.data.Part
import com.example.geminisimilarity.network.RetrofitClient
import kotlin.math.sqrt

class EmbeddingRepository {

    private val api = RetrofitClient.geminiApi

    // Apni Gemini API key yahan daalo
    private val apiKey = "AIzaSyBKaYv5NLUXxNq2xbMCrZ-KWQtFDfbJlck"

    suspend fun embed(text: String): List<Float> {
        val request = EmbedRequest(
            content = ContentBody(parts = listOf(Part(text)))
        )
        return api.getEmbedding(apiKey, request).embedding.values
    }

    fun cosineSimilarity(a: List<Float>, b: List<Float>): Double {
        require(a.size == b.size) { "Vector size mismatch" }
        val dot  = a.zip(b).sumOf { (x, y) -> (x * y).toDouble() }
        val magA = sqrt(a.sumOf { (it * it).toDouble() })
        val magB = sqrt(b.sumOf { (it * it).toDouble() })
        val raw  = if (magA == 0.0 || magB == 0.0) 0.0 else dot / (magA * magB)

        // Gemini ka baseline ~0.40 hota hai
        // Normalize karo: 0.40 → 0.0,  1.0 → 1.0
        val baseline = 0.40
        return ((raw - baseline) / (1.0 - baseline)).coerceIn(0.0, 1.0)
    }
}
