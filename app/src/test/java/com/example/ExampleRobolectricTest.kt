package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.util.AppLocaleHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `read app name string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("WanderCast", appName)
    }

    @Test
    fun `indonesian and french localized strings resolve cleanly`() {
        val baseContext = ApplicationProvider.getApplicationContext<Context>()
        val idCtx = AppLocaleHelper.createLocalizedContext(baseContext, "id").context
        val idRadar = idCtx.getString(R.string.map_mode_vector_radar)
        assertTrue("Expected Indonesian string, got: $idRadar", idRadar.contains("Vektor", ignoreCase = true))

        val frCtx = AppLocaleHelper.createLocalizedContext(baseContext, "fr").context
        val frRadar = frCtx.getString(R.string.map_mode_vector_radar)
        assertTrue("Expected French string, got: $frRadar", frRadar.contains("Hors Ligne", ignoreCase = true))
    }
}
