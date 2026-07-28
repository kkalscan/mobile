package ru.kkalscan.domain.subscription

import io.kotest.matchers.shouldBe
import kotlin.test.Test

class ProOfferGateTest {

    @Test
    fun hideBuyOffers_whenGuestStillHasFreeScans() {
        ProOfferGate.showBuyOffers(isPro = false, scansLeft = 3) shouldBe false
        ProOfferGate.showBuyOffers(isPro = false, scansLeft = 2) shouldBe false
        ProOfferGate.showBuyOffers(isPro = false, scansLeft = 1) shouldBe false
    }

    @Test
    fun showBuyOffers_whenGuestFreeScansExhausted() {
        ProOfferGate.showBuyOffers(isPro = false, scansLeft = 0) shouldBe true
    }

    @Test
    fun hideBuyOffers_whenAlreadyPro() {
        ProOfferGate.showBuyOffers(isPro = true, scansLeft = 0) shouldBe false
        ProOfferGate.showBuyOffers(isPro = true, scansLeft = 3) shouldBe false
    }

    @Test
    fun hideBuyOffers_whenScansLeftUnknown() {
        ProOfferGate.showBuyOffers(isPro = false, scansLeft = null) shouldBe false
    }

    @Test
    fun showTryFreeFirst_onlyForGuestWithScansLeft() {
        ProOfferGate.showTryFreeFirst(isPro = false, scansLeft = 3) shouldBe true
        ProOfferGate.showTryFreeFirst(isPro = false, scansLeft = 1) shouldBe true
        ProOfferGate.showTryFreeFirst(isPro = false, scansLeft = 0) shouldBe false
        ProOfferGate.showTryFreeFirst(isPro = false, scansLeft = null) shouldBe false
        ProOfferGate.showTryFreeFirst(isPro = true, scansLeft = 3) shouldBe false
    }

    @Test
    fun showBuyOffers_forProFeatureEvenWhenFreeScansRemain() {
        ProOfferGate.showBuyOffers(
            isPro = false,
            scansLeft = 3,
            context = ProOfferContext.ProFeature,
        ) shouldBe true
        ProOfferGate.showTryFreeFirst(
            isPro = false,
            scansLeft = 3,
            context = ProOfferContext.ProFeature,
        ) shouldBe false
    }
}
