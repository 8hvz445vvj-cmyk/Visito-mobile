package cz.vistio.app

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import cz.vistio.app.navigation.BackStack
import cz.vistio.app.navigation.Route
import cz.vistio.data.ContentRepository
import cz.vistio.ui.LocalTouchUi
import cz.vistio.ui.R
import cz.vistio.ui.Section
import cz.vistio.ui.components.BottomBar
import cz.vistio.ui.components.SideMenu
import cz.vistio.ui.screens.HomeScreen
import cz.vistio.ui.screens.InfoScreen
import cz.vistio.ui.screens.SettingsScreen
import cz.vistio.ui.screens.categoryLabel
import cz.vistio.ui.screens.statusLabel
import cz.vistio.ui.theme.VistioColors

private val BackStackSaver = listSaver<BackStack, String>(
    save = { stack -> stack.routes.map { it.key } },
    restore = { keys -> BackStack(keys.map { Route.fromKey(it) }) },
)

@Composable
fun VistioApp(repository: ContentRepository) {
    var stack by rememberSaveable(stateSaver = BackStackSaver) { mutableStateOf(BackStack()) }
    val touchUi = LocalTouchUi.current
    var menuFocused by remember { mutableStateOf(false) }
    val menuRequester = remember { FocusRequester() }
    val screenStates = rememberSaveableStateHolder()
    val providers = remember { repository.providerInfos() }

    val goHome = { stack = stack.selectSection(Section.HOME) }

    // Zpět: předchozí obrazovka → na domovské otevřít menu → z menu ukončit aplikaci.
    BackHandler(enabled = stack.canPop) { stack = stack.pop() }
    BackHandler(enabled = !touchUi && !stack.canPop && !menuFocused) { runCatching { menuRequester.requestFocus() } }

    val screen: @Composable () -> Unit = {
        val route = stack.current
        // Po výběru v menu focus zůstává v menu, jinak přejde do obsahu.
        val autoFocus = !touchUi && !menuFocused
        screenStates.SaveableStateProvider(route.key) {
            when (route) {
                is Route.Top -> when (route.section) {
                    Section.HOME -> HomeScreen(
                        providers = providers,
                        autoFocus = autoFocus,
                        onProvider = { stack = stack.push(Route.ProviderDetail(it)) },
                        onCategory = { stack = stack.push(Route.CategoryDetail(it)) },
                    )
                    Section.SETTINGS -> {
                        val context = LocalContext.current
                        val device = remember { readDeviceInfo(context) }
                        SettingsScreen(providers, device, autoFocus)
                    }
                    else -> InfoScreen(
                        title = stringResource(sectionTitle(route.section)),
                        description = stringResource(R.string.section_description),
                        autoFocus = autoFocus,
                        onHome = goHome,
                    )
                }
                is Route.ProviderDetail -> {
                    val provider = providers.first { it.id == route.id }
                    InfoScreen(
                        title = provider.displayName,
                        description = stringResource(
                            R.string.provider_description,
                            stringResource(statusLabel(provider.status)),
                            provider.displayName,
                        ),
                        autoFocus = autoFocus,
                        onHome = goHome,
                    )
                }
                is Route.CategoryDetail -> InfoScreen(
                    title = stringResource(categoryLabel(route.category)),
                    description = stringResource(R.string.category_description),
                    autoFocus = autoFocus,
                    onHome = goHome,
                )
            }
        }
    }

    val background = Modifier.fillMaxSize().background(VistioColors.Background)
    if (touchUi) {
        Column(background.safeDrawingPadding()) {
            Box(Modifier.weight(1f)) { screen() }
            BottomBar(selected = stack.section, onSelect = { stack = stack.selectSection(it) })
        }
    } else {
        Row(background) {
            SideMenu(
                selected = stack.section,
                selectedRequester = menuRequester,
                onFocusChange = { menuFocused = it },
                onSelect = { stack = stack.selectSection(it) },
            )
            Box(Modifier.weight(1f)) { screen() }
        }
    }
}

private fun sectionTitle(section: Section): Int = when (section) {
    Section.HOME -> R.string.menu_home
    Section.SEARCH -> R.string.menu_search
    Section.CATEGORIES -> R.string.menu_categories
    Section.FAVORITES -> R.string.menu_favorites
    Section.HISTORY -> R.string.menu_history
    Section.SETTINGS -> R.string.menu_settings
}
