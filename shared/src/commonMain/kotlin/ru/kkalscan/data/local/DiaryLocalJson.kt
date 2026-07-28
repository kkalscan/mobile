package ru.kkalscan.data.local

import kotlinx.serialization.json.Json

internal object DiaryLocalJson {
    val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = true
    }
}
