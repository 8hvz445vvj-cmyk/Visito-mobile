package cz.vistio.app.navigation

import cz.vistio.domain.ProviderId
import cz.vistio.ui.Section
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class NavigatorTest {
    @Test
    fun homeIsRootAndCannotBePopped() {
        val stack = BackStack()
        assertFalse(stack.canPop)
        assertEquals(stack, stack.pop())
    }

    @Test
    fun backReturnsToPreviousScreen() {
        val stack = BackStack().push(Route.ProviderDetail(ProviderId.CT))
        assertEquals(Route.Top(Section.HOME), stack.pop().current)
    }

    @Test
    fun selectingSectionsDoesNotGrowStack() {
        val stack = BackStack().selectSection(Section.SEARCH).selectSection(Section.SETTINGS)
        assertEquals(2, stack.routes.size)
        assertEquals(Section.SETTINGS, stack.section)
        assertEquals(1, stack.selectSection(Section.HOME).routes.size)
    }

    @Test
    fun routeKeysRoundTrip() {
        val routes = BackStack().push(Route.ProviderDetail(ProviderId.NOVA)).routes
        assertEquals(routes, routes.map { Route.fromKey(it.key) })
    }
}
