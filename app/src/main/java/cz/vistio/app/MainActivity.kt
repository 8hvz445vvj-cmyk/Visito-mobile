package cz.vistio.app

import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import cz.vistio.ui.LocalTouchUi
import cz.vistio.ui.theme.VistioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        val repository = (application as VistioApplication).container.repository
        val touchUi = !packageManager.hasSystemFeature(PackageManager.FEATURE_LEANBACK)
        setContent {
            CompositionLocalProvider(LocalTouchUi provides touchUi) {
                VistioTheme {
                    VistioApp(repository)
                }
            }
        }
    }
}
