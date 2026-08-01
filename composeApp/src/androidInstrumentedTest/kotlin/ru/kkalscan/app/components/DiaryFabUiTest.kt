package ru.kkalscan.app.components

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.ComposeContentTestRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import ru.kkalscan.app.theme.KkalScanTheme

@RunWith(AndroidJUnit4::class)
class DiaryFabUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun mainFab_onTodayTab_expandsToFoodActions_thenCollapses() {
        composeTestRule.setContent {
            KkalScanTheme {
                KkalBottomBar(
                    selectedTab = AppTab.Today,
                    onTabSelected = {},
                    onDescribeClick = {},
                    onAddWorkoutClick = {},
                    onScanClick = {},
                )
            }
        }

        composeTestRule.onAllNodesWithTag("diary-fab-describe-food").assertCountEquals(0)
        composeTestRule.onAllNodesWithTag("diary-fab-scan-photo").assertCountEquals(0)
        composeTestRule.onNodeWithTag("diary-fab-add-workout").assertIsDisplayed()
        composeTestRule.onAllNodesWithTag("diary-main-fab").assertCountEquals(1)

        composeTestRule.onNodeWithTag("diary-main-fab").performClick()
        composeTestRule.waitForFabActions(visible = true)

        composeTestRule.onNodeWithTag("diary-fab-describe-food").assertIsDisplayed()
        composeTestRule.onNodeWithTag("diary-fab-scan-photo").assertIsDisplayed()
        composeTestRule.onNodeWithTag("diary-fab-add-workout").assertIsDisplayed()
        composeTestRule.onAllNodesWithTag("diary-main-fab").assertCountEquals(1)

        composeTestRule.onNodeWithTag("diary-main-fab").performClick()
        composeTestRule.waitForFabActions(visible = false)

        composeTestRule.onAllNodesWithTag("diary-fab-describe-food").assertCountEquals(0)
        composeTestRule.onAllNodesWithTag("diary-fab-scan-photo").assertCountEquals(0)
        composeTestRule.onNodeWithTag("diary-fab-add-workout").assertIsDisplayed()
    }

    @Test
    fun collapsedState_showsMainFabAndWorkoutFab() {
        composeTestRule.setContent {
            KkalScanTheme {
                KkalBottomBar(
                    selectedTab = AppTab.Today,
                    onTabSelected = {},
                    onDescribeClick = {},
                    onAddWorkoutClick = {},
                    onScanClick = {},
                )
            }
        }

        composeTestRule.onAllNodesWithTag("diary-main-fab").assertCountEquals(1)
        composeTestRule.onNodeWithTag("diary-fab-add-workout").assertIsDisplayed()
        composeTestRule.onAllNodesWithTag("diary-fab-describe-food").assertCountEquals(0)
        composeTestRule.onAllNodesWithTag("diary-fab-scan-photo").assertCountEquals(0)
    }

    @Test
    fun workoutFab_invokesOnAddWorkoutClick() {
        var workoutClicked = false
        composeTestRule.setContent {
            KkalScanTheme {
                KkalBottomBar(
                    selectedTab = AppTab.Today,
                    onTabSelected = {},
                    onDescribeClick = {},
                    onAddWorkoutClick = { workoutClicked = true },
                    onScanClick = {},
                )
            }
        }

        composeTestRule.onNodeWithTag("diary-fab-add-workout").performClick()
        assert(workoutClicked)
    }

    @Test
    fun scanFab_invokesOnScanClick_whenExpanded() {
        var scanClicked = false
        composeTestRule.setContent {
            KkalScanTheme {
                KkalBottomBar(
                    selectedTab = AppTab.Today,
                    onTabSelected = {},
                    onDescribeClick = {},
                    onAddWorkoutClick = {},
                    onScanClick = { scanClicked = true },
                )
            }
        }

        composeTestRule.onNodeWithTag("diary-main-fab").performClick()
        composeTestRule.waitForFabActions(visible = true)
        composeTestRule.onNodeWithTag("diary-fab-scan-photo").performClick()
        assert(scanClicked)
    }

    @Test
    fun fabs_hiddenOnJournalTab() {
        composeTestRule.setContent {
            KkalScanTheme {
                KkalBottomBar(
                    selectedTab = AppTab.Journal,
                    onTabSelected = {},
                    onDescribeClick = {},
                    onAddWorkoutClick = {},
                    onScanClick = {},
                )
            }
        }

        composeTestRule.onAllNodesWithTag("diary-main-fab").assertCountEquals(0)
        composeTestRule.onAllNodesWithTag("diary-fab-add-workout").assertCountEquals(0)
    }

    private fun ComposeContentTestRule.waitForFabActions(visible: Boolean) {
        waitUntil(timeoutMillis = 5_000) {
            val hasActions = onAllNodesWithTag("diary-fab-describe-food")
                .fetchSemanticsNodes()
                .isNotEmpty()
            hasActions == visible
        }
    }
}
