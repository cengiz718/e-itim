package com.example.utils

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

/**
 * Offline-first Android TTS helper.
 * Requests made before the engine is ready are queued instead of being silently dropped.
 */
class TextToSpeechHelper(context: Context) {
    private val appContext = context.applicationContext
    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var isClosed = false
    private var pendingText: String? = null

    init {
        try {
            tts = TextToSpeech(appContext) { status ->
                if (isClosed) return@TextToSpeech
                if (status == TextToSpeech.SUCCESS) {
                    val engine = tts ?: return@TextToSpeech
                    val result = try {
                        engine.setLanguage(Locale("tr", "TR"))
                    } catch (_: Exception) {
                        TextToSpeech.LANG_NOT_SUPPORTED
                    }
                    isInitialized = result != TextToSpeech.LANG_MISSING_DATA &&
                        result != TextToSpeech.LANG_NOT_SUPPORTED
                    if (isInitialized) {
                        pendingText?.let { text ->
                            pendingText = null
                            speakNow(text, 0.9f)
                        }
                    }
                }
            }
        } catch (_: Exception) {
            tts = null
            isInitialized = false
        }
    }

    fun speak(text: String, rate: Float = 0.9f) {
        val cleanText = text.trim()
        if (cleanText.isEmpty() || isClosed) return
        if (!isInitialized) {
            pendingText = cleanText
            return
        }
        speakNow(cleanText, rate)
    }

    private fun speakNow(text: String, rate: Float) {
        val engine = tts ?: return
        engine.setSpeechRate(rate.coerceIn(0.5f, 1.5f))
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "minik-ceylan-utterance")
    }

    fun stop() {
        pendingText = null
        tts?.stop()
    }

    fun shutdown() {
        if (isClosed) return
        isClosed = true
        pendingText = null
        isInitialized = false
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
