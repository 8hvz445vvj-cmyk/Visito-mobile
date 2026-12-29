package cz.vistio.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Text
import cz.vistio.ui.R
import cz.vistio.ui.components.FocusCard
import cz.vistio.ui.components.ScreenHeader
import cz.vistio.ui.components.rememberFocusMemory
import cz.vistio.ui.theme.VistioDimens

/** Obrazovka s vysvětlením a jedním tlačítkem zpět (pro části, které se teprve připravují). */
@Composable
fun InfoScreen(title: String, description: String, autoFocus: Boolean, onHome: () -> Unit) {
    val focus = rememberFocusMemory(defaultKey = "home", autoFocus = autoFocus)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = VistioDimens.ScreenHorizontal, vertical = VistioDimens.ScreenVertical),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        ScreenHeader(title, description)
        FocusCard(onClick = onHome, modifier = focus.modifier("home")) {
            Text(
                stringResource(R.string.back_home),
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
            )
        }
    }
}
