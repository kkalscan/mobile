package ru.kkalscan.domain.subscription

enum class ProOfferContext {
    /** Sell Pro after free daily scans are gone (profile, limit hit, paywall deeplink). */
    ScanQuota,

    /** Pro-only feature (e.g. dietitian insight) — allow buy with scans still left. */
    ProFeature,
}

/**
 * When to show Pro buy buttons vs "try free scans first".
 * Guests keep free daily scans; for [ProOfferContext.ScanQuota] sell only after quota is exhausted.
 */
object ProOfferGate {
    fun showBuyOffers(
        isPro: Boolean,
        scansLeft: Int?,
        context: ProOfferContext = ProOfferContext.ScanQuota,
    ): Boolean =
        when {
            isPro -> false
            context == ProOfferContext.ProFeature -> true
            else -> scansLeft != null && scansLeft <= 0
        }

    fun showTryFreeFirst(
        isPro: Boolean,
        scansLeft: Int?,
        context: ProOfferContext = ProOfferContext.ScanQuota,
    ): Boolean =
        !isPro &&
            context == ProOfferContext.ScanQuota &&
            scansLeft != null &&
            scansLeft > 0
}
