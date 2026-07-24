package ru.kkalscan.presentation.scan

import io.kotest.matchers.shouldBe
import kotlin.test.Test

class DescribeErrorBannerPolicyTest {

    @Test
    fun hideBanner_whenLimitHitEvenIfErrorMessageSet() {
        DescribeErrorBannerPolicy.shouldShow(
            errorMessage = "На сегодня бесплатные сканы закончились",
            limitHit = true,
        ) shouldBe false
    }

    @Test
    fun showBanner_whenNetworkError() {
        DescribeErrorBannerPolicy.shouldShow(
            errorMessage = "Нет сети. Проверьте подключение.",
            limitHit = false,
        ) shouldBe true
    }

    @Test
    fun hideBanner_whenNoError() {
        DescribeErrorBannerPolicy.shouldShow(
            errorMessage = null,
            limitHit = false,
        ) shouldBe false
    }
}
