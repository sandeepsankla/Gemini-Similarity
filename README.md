# Gemini Similarity App 🔍

An Android app that compares two texts using **Google Gemini Embedding API** and calculates their semantic similarity using **Cosine Similarity**.

## Demo

| Similar Texts | Different Texts |
|--------------|-----------------|
| `Kotlin is great` vs `Kotlin ek achhi lang hai` → **0.73** | `Kotlin is great` vs `Aaj barish hai` → **0.24** |
| `Hot coffee` vs `Cold coffee` → **0.70** | `I am male` vs `Aaj barish hai` → **0.15** |

## How It Works

```
User Text
    ↓
Retrofit → POST Gemini Embedding API
    ↓
Float Vector (3072 dimensions)
    ↓
Cosine Similarity + Normalization
    ↓
Score (0.0 – 1.0)
```

## Score Guide

| Score | Meaning |
|-------|---------|
| `0.70 – 1.0` | Bahut similar (Very similar) |
| `0.35 – 0.70` | Thoda similar (Somewhat related) |
| `0.00 – 0.35` | Alag alag (Different) |

> **Note:** Gemini embeddings have a baseline of ~0.40, so scores are normalized using:
> `normalized = (raw - 0.40) / (1.0 - 0.40)`

## Tech Stack

| Layer | Technology |
|-------|-----------|
| **UI** | Jetpack Compose (Material3) |
| **Language** | Kotlin |
| **Architecture** | Clean Architecture (data / domain / presentation) |
| **DI** | Hilt |
| **Async** | Coroutines + StateFlow |
| **Network** | Retrofit2 + OkHttp |
| **Embedding Model** | `gemini-embedding-001` |

## Project Structure

```
app/
├── data/
│   ├── Models.kt            # Request / Response data classes
├── network/
│   ├── GeminiApi.kt         # Retrofit interface
│   └── RetrofitClient.kt    # OkHttp + Retrofit setup
├── repository/
│   └── EmbeddingRepository.kt  # API call + cosine similarity
├── viewmodel/
│   └── EmbeddingViewModel.kt   # StateFlow + viewModelScope
└── ui/
    └── MainActivity.kt      # Compose UI
```

## Setup

### 1. Get Gemini API Key
- Go to [Google AI Studio](https://aistudio.google.com)
- Click **"Get API Key"** → Free tier available

### 2. Add API Key
Open `app/src/main/java/com/example/geminisimilarity/repository/EmbeddingRepository.kt`:
```kotlin
private val apiKey = "YOUR_GEMINI_API_KEY"  // ← paste here
```

### 3. Run
```bash
./gradlew assembleDebug
```
Or press **▶ Run** in Android Studio.

## Requirements

- Android Studio Hedgehog or later
- Min SDK: 26 (Android 8.0)
- Target SDK: 36
- Gemini API Key (free at aistudio.google.com)

## API Reference

**Endpoint:**
```
POST https://generativelanguage.googleapis.com/v1beta/models/gemini-embedding-001:embedContent
```

**Request:**
```json
{
  "content": {
    "parts": [{ "text": "your text here" }]
  }
}
```

**Response:**
```json
{
  "embedding": {
    "values": [0.024, -0.067, ...]  // 3072 floats
  }
}
```

## License

```
MIT License — free to use, modify, and distribute.
```
