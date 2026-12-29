package cz.vistio.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Border
import androidx.tv.material3.ClickableSurfaceDefaults
import androidx.tv.material3.Surface
import cz.vistio.ui.LocalTouchUi
import cz.vistio.ui.theme.VistioColors
import cz.vistio.ui.theme.VistioDimens

/** Jednotný ovladatelný prvek se zřetelným focusem. */
@Composable
fun FocusCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: androidx.compose.ui.graphics.Color = VistioColors.Card,
    content: @Composable BoxScope.() -> Unit,
) {
    val shape = RoundedCornerShape(VistioDimens.CardCorner)
    if (LocalTouchUi.current) {
        // TV prvky nereagují spolehlivě na dotyk, na telefonu proto použijeme běžné klepnutí.
        Box(modifier = modifier.clip(shape).background(containerColor).clickable(onClick = onClick)) {
            content()
        }
        return
    }
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = ClickableSurfaceDefaults.shape(shape = shape),
        colors = ClickableSurfaceDefaults.colors(
            containerColor = containerColor,
            contentColor = VistioColors.Text,
            focusedContainerColor = VistioColors.CardFocused,
            focusedContentColor = VistioColors.Text,
            pressedContainerColor = VistioColors.CardFocused,
            pressedContentColor = VistioColors.Text,
        ),
        scale = ClickableSurfaceDefaults.scale(focusedScale = 1.06f),
        border = ClickableSurfaceDefaults.border(
            focusedBorder = Border(border = BorderStroke(2.dp, VistioColors.Accent), shape = shape),
        ),
        content = content,
    )
}
