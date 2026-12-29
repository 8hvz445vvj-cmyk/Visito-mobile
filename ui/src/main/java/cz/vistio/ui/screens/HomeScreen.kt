package cz.vistio.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Text
import cz.vistio.domain.Category
import cz.vistio.domain.ProviderId
import cz.vistio.domain.ProviderInfo
import cz.vistio.ui.R
import cz.vistio.ui.components.FocusCard
import cz.vistio.ui.components.FocusMemory
import cz.vistio.ui.components.rememberFocusMemory
import cz.vistio.ui.theme.VistioColors
import cz.vistio.ui.theme.VistioDimens

@Composable
fun HomeScreen(
    providers: List<ProviderInfo>,
    autoFocus: Boolean,
    onProvider: (ProviderId) -> Unit,
    onCategory: (Category) -> Unit,
) {
    val first = providers.firstOrNull()?.id?.name.orEmpty()
    val focus = rememberFocusMemory(defaultKey = first, autoFocus = autoFocus)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = VistioDimens.ScreenVertical),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        item { Hero() }
        item {
            RowTitle(stringResource(R.string.row_providers))
            LazyRow(
                contentPadding = PaddingValues(horizontal = VistioDimens.ScreenHorizontal, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(VistioDimens.Gap),
            ) {
                items(providers, key = { it.id.name }) { provider ->
                    Tile(
                        title = provider.displayName,
                        subtitle = stringResource(statusLabel(provider.status)),
                        focus = focus,
                        focusKey = provider.id.name,
                        onClick = { onProvider(provider.id) },
                    )
                }
            }
        }
        item {
            RowTitle(stringResource(R.string.row_categories))
            LazyRow(
                contentPadding = PaddingValues(horizontal = VistioDimens.ScreenHorizontal, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(VistioDimens.Gap),
            ) {
                items(Category.entries, key = { it.name }) { category ->
                    Tile(
                        title = stringResource(categoryLabel(category)),
                        subtitle = stringResource(R.string.in_progress),
                        focus = focus,
                        focusKey = category.name,
                        onClick = { onCategory(category) },
                    )
                }
            }
        }
    }
}

@Composable
private fun Hero() {
    Column(
        modifier = Modifier
            .padding(horizontal = VistioDimens.ScreenHorizontal)
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(listOf(VistioColors.Blue.copy(alpha = 0.35f), VistioColors.Card)),
                RoundedCornerShape(VistioDimens.CardCorner),
            )
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(stringResource(R.string.app_title), fontSize = 36.sp, fontWeight = FontWeight.Bold, color = VistioColors.Text)
        Text(stringResource(R.string.hero_text), fontSize = 16.sp, color = VistioColors.TextMuted)
    }
}

@Composable
private fun RowTitle(title: String) {
    Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        color = VistioColors.Text,
        modifier = Modifier.padding(horizontal = VistioDimens.ScreenHorizontal),
    )
}

@Composable
private fun Tile(title: String, subtitle: String, focus: FocusMemory, focusKey: String, onClick: () -> Unit) {
    FocusCard(onClick = onClick, modifier = Modifier.width(220.dp).height(112.dp).then(focus.modifier(focusKey))) {
        Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
            Text(subtitle, fontSize = 13.sp, color = VistioColors.TextMuted, maxLines = 1)
        }
    }
}
