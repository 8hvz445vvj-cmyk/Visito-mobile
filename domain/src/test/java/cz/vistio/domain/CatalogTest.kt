package cz.vistio.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class CatalogTest {
    private val item = ContentItem("1", "Test", ProviderId.CT, Category.FILMS)

    @Test
    fun emptyRowsAreHidden() {
        val rows = listOf(ContentRow(RowKind.NEW, emptyList()), ContentRow(RowKind.FILMS, listOf(item)))
        assertEquals(listOf(RowKind.FILMS), visibleRows(rows).map { it.kind })
    }

    @Test
    fun rowsFollowFixedOrder() {
        val rows = listOf(ContentRow(RowKind.SERIES, listOf(item)), ContentRow(RowKind.NEW, listOf(item)))
        assertEquals(listOf(RowKind.NEW, RowKind.SERIES), visibleRows(rows).map { it.kind })
    }
}
