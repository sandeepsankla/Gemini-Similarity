package com.example.geminisimilarity.data

// ── Request ──────────────────────────────────────────────────────────────────

data class EmbedRequest(
    val content: ContentBody
)

data class ContentBody(
    val parts: List<Part>
)

data class Part(
    val text: String
)

// ── Response ─────────────────────────────────────────────────────────────────

data class EmbedResponse(
    val embedding: EmbeddingValues
)

data class EmbeddingValues(
    val values: List<Float>
)
