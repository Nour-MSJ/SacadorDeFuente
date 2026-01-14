package com.example.sacadordefuente.model.repository

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URI

class WebRepository(private val context: Context) {
    suspend fun httpGet(urlString: String): String = withContext(Dispatchers.IO) {
        val url = URI.create(urlString).toURL()
        val connection = url.openConnection() as HttpURLConnection
        val response: String
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000
            connection.setRequestProperty(
                "User-Agent",
                "Mozilla/5.0 (Android)"
            )
            response = connection.inputStream
                .bufferedReader()
                .use { it.readText() }
        } finally {
            connection.disconnect()
        }
        return@withContext response
    }
}