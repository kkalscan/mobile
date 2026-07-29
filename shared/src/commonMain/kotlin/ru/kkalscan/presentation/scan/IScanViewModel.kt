package ru.kkalscan.presentation.scan

import ru.kkalscan.domain.model.Dish
import ru.kkalscan.domain.model.MealType
import ru.kkalscan.domain.model.ScanResult
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

data class ScanUiState(
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val result: ScanResult? = null,
    /** AI baseline portions — used for ½ / 2× chips. */
    val baselineDishes: List<Dish> = emptyList(),
    val photoBytes: ByteArray? = null,
    /** Original text when the meal was recognized from a description (not a photo). */
    val descriptionText: String? = null,
    val selectedMealType: MealType = defaultMealType(),
    val errorMessage: String? = null,
    val limitHit: Boolean = false,
    val scansLeft: Int? = null,
    /** Phrase from backend after successful add-to-diary; null if absent. */
    val encouragementText: String? = null,
    val encouragementMood: String? = null,
)

interface IScanViewModel {
    val state: kotlinx.coroutines.flow.StateFlow<ScanUiState>
    suspend fun scanPhoto(photoBytes: ByteArray)
    suspend fun describeText(description: String)
    suspend fun grantAdBonus()
    suspend fun addToDiary(): Result<Unit>
    fun selectMealType(mealType: MealType)
    fun adjustDishGrams(index: Int, deltaGrams: Int)
    fun scaleDishFromBaseline(index: Int, factor: Double)
    fun removeDish(index: Int)
    fun reset()
    fun clearError()
    fun onProActivated()
    fun launchAddToDiary(onSuccess: () -> Unit = {})
}

fun defaultMealType(): MealType {
    val hour = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).hour
    return when (hour) {
        in 5..10 -> MealType.breakfast
        in 11..15 -> MealType.lunch
        in 16..21 -> MealType.dinner
        else -> MealType.snack
    }
}
