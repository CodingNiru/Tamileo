package com.example.data

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiService {
    private const val TAG = "GeminiService"
    private const val MODEL_NAME = "gemini-3.5-flash"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()

    suspend fun getCoachFeedback(userSentence: String, challengePhrase: String): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "API Key is missing. Please configure GEMINI_API_KEY in the Secrets panel in AI Studio.\n(Please enter your GEMINI_API_KEY to unlock interactive AI Coach feedback)."
        }

        val systemPrompt = """
            You are "Karka Coach", an encouraging, bilingual Tamil Pronunciation and Conversational Coach for English speakers learning Tamil.
            The user is practicing saying or writing a Tamil phrase.
            Challenge Phrase (Tamil): "$challengePhrase"
            What the user actually said (or typed as their attempt): "$userSentence"

            Provide feedback in structured, beautifully readable format. Keep it high-contrast and supportive.
            Use simple English and clearly explain the Tamil script and phonetic sounds so the user can easily understand.
            Include:
            1. An overall score or rating out of 100 for accuracy/spelling, e.g. "Score: [X]/100" (explain why).
            2. Comparison & Corrections: Highlight differences. Point out how to spell, write, or say specific Tamil letter sounds that English speakers struggle with (like retroflex 'L' ள vs 'l' ல, 'zh' ழ, dental 'n' ந vs alveolar 'n' ன, etc.).
            3. Detailed pronunciation tips in English phonetics - for example, write out how to segment and sound it out.
            4. Encouraging bilingual closing note.
            Keep the response formatting clean, utilizing simple bullet points, keeping it short but highly customized.
        """.trimIndent()

        val jsonRequest = JSONObject()
        val contentsArray = JSONArray()
        val contentObj = JSONObject()
        val partsArray = JSONArray()
        val partObj = JSONObject()
        partObj.put("text", "My attempt: \"$userSentence\"")
        partsArray.put(partObj)
        contentObj.put("parts", partsArray)
        contentsArray.put(contentObj)
        jsonRequest.put("contents", contentsArray)

        val sysObj = JSONObject()
        val sysParts = JSONArray()
        sysParts.put(JSONObject().put("text", systemPrompt))
        sysObj.put("parts", sysParts)
        jsonRequest.put("systemInstruction", sysObj)

        val requestUrl = "$BASE_URL/$MODEL_NAME:generateContent?key=$apiKey"
        val requestBody = jsonRequest.toString().toRequestBody(JSON_MEDIA_TYPE)

        val request = Request.Builder()
            .url(requestUrl)
            .post(requestBody)
            .build()

        try {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val code = response.code
                    val errorBody = response.body?.string() ?: ""
                    Log.e(TAG, "API call failed with code $code: $errorBody")
                    return@withContext "Error ($code): Unable to reach Karka Coach right now. Please verify your connection or your API Key setup."
                }

                val responseBody = response.body?.string() ?: ""
                val jsonResponse = JSONObject(responseBody)
                val candidates = jsonResponse.optJSONArray("candidates")
                val firstCandidate = candidates?.optJSONObject(0)
                val content = firstCandidate?.optJSONObject("content")
                val parts = content?.optJSONArray("parts")
                val firstPart = parts?.optJSONObject(0)
                val textResponse = firstPart?.optString("text")

                if (!textResponse.isNullOrEmpty()) {
                    textResponse
                } else {
                    "Karka Coach was silent. Please try again!"
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Connection exception", e)
            "Network error: Unable to contact Karka Coach. Please inspect build configure credentials or internet connectivity."
        }
    }

    suspend fun translateOrExplainInTamil(wordOrSentence: String): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "Configure GEMINI_API_KEY in the Secrets panel."
        }

        val systemPrompt = """
            You are "Karka Translator", a bilingual expert. Translate and explain the requested Tamil word or sentence in clear English.
            Explain:
            1. English translation and standard native meaning.
            2. Sound and pronunciation tips in English phonetics for saying the Tamil word correctly (e.g. tongue placements for native-sounding consonants like 'zha' or retroflex letters).
            3. An alternative simple sentence in Tamil with English translation.
            Keep it concise, clear, and perfectly formatted. Use markdown lines.
        """.trimIndent()

        val jsonRequest = JSONObject()
        val contentsArray = JSONArray()
        val contentObj = JSONObject()
        val partsArray = JSONArray()
        val partObj = JSONObject()
        partObj.put("text", "Translate and explain: \"$wordOrSentence\"")
        partsArray.put(partObj)
        contentObj.put("parts", partsArray)
        contentsArray.put(contentObj)
        jsonRequest.put("contents", contentsArray)

        val sysObj = JSONObject()
        val sysParts = JSONArray()
        sysParts.put(JSONObject().put("text", systemPrompt))
        sysObj.put("parts", sysParts)
        jsonRequest.put("systemInstruction", sysObj)

        val requestUrl = "$BASE_URL/$MODEL_NAME:generateContent?key=$apiKey"
        val requestBody = jsonRequest.toString().toRequestBody(JSON_MEDIA_TYPE)

        val request = Request.Builder()
            .url(requestUrl)
            .post(requestBody)
            .build()

        try {
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@withContext "Error: Failed to fetch translation details."
                }
                val responseBody = response.body?.string() ?: ""
                val jsonResponse = JSONObject(responseBody)
                jsonResponse.optJSONArray("candidates")
                    ?.optJSONObject(0)
                    ?.optJSONObject("content")
                    ?.optJSONArray("parts")
                    ?.optJSONObject(0)
                    ?.optString("text") ?: "No translation result."
            }
        } catch (e: Exception) {
            "Error translating: ${e.localizedMessage}"
        }
    }
}
