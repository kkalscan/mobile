package ru.kkalscan.domain.model

import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class EncouragementParsingTest {
    private val json = Json { ignoreUnknownKeys = true; isLenient = true }

    @Test
    fun createDiaryEntryResponse_parsesEncouragement() {
        val payload =
            """
            {
              "entry": {
                "id": "entry-1",
                "created_at": "2026-06-14T12:00:00Z",
                "meal_type": "lunch",
                "total_kcal": 120,
                "dishes": [{"name":"Салат","grams":250,"kcal":120,"protein":8,"fat":4,"carbs":12,"fiber":9}]
              },
              "scans_left": 2,
              "encouragement": {
                "mood": "good",
                "text": "Записал — уже победа.",
                "source": "rules"
              }
            }
            """.trimIndent()

        val response = json.decodeFromString(CreateDiaryEntryResponse.serializer(), payload)

        assertEquals("good", response.encouragement!!.mood)
        assertEquals("Записал — уже победа.", response.encouragement!!.text)
        assertEquals("rules", response.encouragement!!.source)
    }

    @Test
    fun createDiaryEntryResponse_withoutEncouragement_stillParses() {
        val payload =
            """
            {
              "entry": {
                "id": "entry-1",
                "created_at": "2026-06-14T12:00:00Z",
                "meal_type": "lunch",
                "total_kcal": 120,
                "dishes": []
              },
              "scans_left": 2
            }
            """.trimIndent()

        val response = json.decodeFromString(CreateDiaryEntryResponse.serializer(), payload)
        assertNull(response.encouragement)
        assertEquals(120, response.entry.totalKcal)
    }
}
