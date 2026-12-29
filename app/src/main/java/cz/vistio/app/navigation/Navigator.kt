package cz.vistio.app.navigation

import cz.vistio.domain.Category
import cz.vistio.domain.ProviderId
import cz.vistio.ui.Section

sealed interface Route {
    val key: String

    data class Top(val section: Section) : Route {
        override val key: String get() = "top:${section.name}"
    }

    data class ProviderDetail(val id: ProviderId) : Route {
        override val key: String get() = "provider:${id.name}"
    }

    data class CategoryDetail(val category: Category) : Route {
        override val key: String get() = "category:${category.name}"
    }

    companion object {
        fun fromKey(key: String): Route {
            val (type, value) = key.split(":", limit = 2)
            return when (type) {
                "provider" -> ProviderDetail(ProviderId.valueOf(value))
                "category" -> CategoryDetail(Category.valueOf(value))
                else -> Top(Section.valueOf(value))
            }
        }
    }
}

/** Neměnný zásobník obrazovek. Domovská obrazovka je vždy na dně. */
data class BackStack(val routes: List<Route> = listOf(Route.Top(Section.HOME))) {
    val current: Route get() = routes.last()
    val canPop: Boolean get() = routes.size > 1
    val section: Section get() = routes.filterIsInstance<Route.Top>().last().section

    fun push(route: Route): BackStack = if (route == current) this else BackStack(routes + route)

    fun pop(): BackStack = if (canPop) BackStack(routes.dropLast(1)) else this

    fun selectSection(section: Section): BackStack =
        if (section == Section.HOME) BackStack() else BackStack(listOf(Route.Top(Section.HOME), Route.Top(section)))
}
