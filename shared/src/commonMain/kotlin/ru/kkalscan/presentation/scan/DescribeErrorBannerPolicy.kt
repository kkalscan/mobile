package ru.kkalscan.presentation.scan

/** Whether the describe-food sheet should show the retry error banner. */
object DescribeErrorBannerPolicy {
    fun shouldShow(errorMessage: String?, limitHit: Boolean): Boolean =
        errorMessage != null && !limitHit
}
