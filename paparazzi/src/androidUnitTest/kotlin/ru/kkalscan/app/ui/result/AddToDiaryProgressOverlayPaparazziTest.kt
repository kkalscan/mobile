package ru.kkalscan.app.ui.result

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import org.junit.Rule
import org.junit.Test
import ru.kkalscan.app.theme.KkalScanTheme

class AddToDiaryProgressOverlayPaparazziTest {

    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_5,
        theme = "android:Theme.Material.Light.NoActionBar",
        showSystemUi = false,
    )

    @Test
    fun success_withEncouragement() {
        paparazzi.snapshot(name = "success_encouragement") {
            KkalScanTheme {
                AddToDiaryProgressOverlay(
                    success = true,
                    encouragementText = "Записал — уже победа.",
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }

    @Test
    fun saving() {
        paparazzi.snapshot(name = "saving") {
            KkalScanTheme {
                AddToDiaryProgressOverlay(
                    success = false,
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }
}
