package cz.vistio.domain

enum class Category { FILMS, SERIES, ENTERTAINMENT, DOCUMENTARIES }

enum class RowKind { CONTINUE_WATCHING, NEW, POPULAR, RECOMMENDED, FILMS, SERIES, ENTERTAINMENT, DOCUMENTARIES }

data class ContentItem(
    val id: String,
    val title: String,
    val provider: ProviderId,
    val category: Category,
)

data class ContentRow(
    val kind: RowKind,
    val items: List<ContentItem>,
)

/** Na domovské obrazovce se ukazují jen řady, které mají skutečná data. */
fun visibleRows(rows: List<ContentRow>): List<ContentRow> =
    rows.filter { it.items.isNotEmpty() }.sortedBy { it.kind.ordinal }
