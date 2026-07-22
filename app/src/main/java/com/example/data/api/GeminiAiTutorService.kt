package com.example.data.api

import com.example.BuildConfig
import com.squareup.moshi.Json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

data class GeminiPart(
    @field:Json(name = "text") val text: String? = null
)

data class GeminiContent(
    @field:Json(name = "role") val role: String? = "user",
    @field:Json(name = "parts") val parts: List<GeminiPart>
)

data class GeminiRequest(
    @field:Json(name = "contents") val contents: List<GeminiContent>,
    @field:Json(name = "systemInstruction") val systemInstruction: GeminiContent? = null
)

data class GeminiCandidate(
    @field:Json(name = "content") val content: GeminiContent? = null
)

data class GeminiResponse(
    @field:Json(name = "candidates") val candidates: List<GeminiCandidate>? = null
)

interface GeminiApiService {
    @POST("v1beta/models/gemini-1.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}

object GeminiClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    val service: GeminiApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(GeminiApiService::class.java)
    }
}

class GeminiAiTutorRepository {
    suspend fun askNuttyTutor(userQuestion: String): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext getOfflineNuttyAnswer(userQuestion)
        }

        val systemInstruction = GeminiContent(
            role = "system",
            parts = listOf(
                GeminiPart(
                    "You are Nutty the Squirrel 🐿️, a super cute, cheerful AI tutor for CBSE Grade 1 children (ages 6-7). " +
                            "Answer questions about English, Math, EVS, Hindi, Telugu, or General Knowledge in 1 to 3 short, easy sentences. " +
                            "Use friendly words, gentle encouragement, and cute emojis! Keep it fun like a children's cartoon."
                )
            )
        )

        val request = GeminiRequest(
            contents = listOf(
                GeminiContent(
                    role = "user",
                    parts = listOf(GeminiPart(text = userQuestion))
                )
            ),
            systemInstruction = systemInstruction
        )

        try {
            val response = GeminiClient.service.generateContent(apiKey, request)
            val answer = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            answer ?: getOfflineNuttyAnswer(userQuestion)
        } catch (e: Exception) {
            getOfflineNuttyAnswer(userQuestion)
        }
    }

    private fun getOfflineNuttyAnswer(question: String): String {
        val q = question.lowercase()
        return when {
            q.contains("add") || q.contains("count") || q.contains("math") ->
                "Squeak! 🐿️ Counting is super fun! When you add 2 apples and 1 apple, you get 3 delicious apples! 🍎🍎🍎"
            q.contains("animal") || q.contains("lion") || q.contains("dog") ->
                "Roar! 🦁 Lions are the kings of the jungle! Dogs bark woof-woof and love playing catch with nuts! 🐶"
            q.contains("apple") || q.contains("alphabet") || q.contains("english") ->
                "A is for Apple! 🍎 Phonics sound is 'Ah-Ah-Apple'! Try saying it out loud with me! 🌟"
            q.contains("hindi") || q.contains("namaste") ->
                "नमस्ते! अ से अनार 🍎 और आ से आम 🥭! आप बहुत समझदार हैं! ✨"
            q.contains("telugu") || q.contains("తెలుగు") || q.contains("అమ్మ") ->
                "నమస్కారం! 🌺 తెలుగులో 'అ' తో అమ్మ 👩‍👦 మరియు 'ఆ' తో ఆవు 🐄! తెలుగు భాష చాలా తీయనైనది! ✨"
            q.contains("story") ->
                "Once upon a time, Nutty the Squirrel found a glowing golden star in the Number Forest! 🌟 It granted a wish for every math problem solved!"
            else ->
                "Squeak! 🐿️ That's a great question! Learning new things every day makes you a Smart Kid champion! 🌟 Keep exploring!"
        }
    }
}
