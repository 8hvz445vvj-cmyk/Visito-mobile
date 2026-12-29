package cz.vistio.ui.screens

import androidx.annotation.StringRes
import cz.vistio.domain.Category
import cz.vistio.domain.IntegrationStatus
import cz.vistio.ui.R

@StringRes
fun categoryLabel(category: Category): Int = when (category) {
    Category.FILMS -> R.string.category_films
    Category.SERIES -> R.string.category_series
    Category.ENTERTAINMENT -> R.string.category_entertainment
    Category.DOCUMENTARIES -> R.string.category_documentaries
}

@StringRes
fun statusLabel(status: IntegrationStatus): Int = when (status) {
    IntegrationStatus.FULL -> R.string.status_full
    IntegrationStatus.PARTIAL -> R.string.status_partial
    IntegrationStatus.REQUIRES_PERMISSION -> R.string.status_requires_permission
    IntegrationStatus.UNSUPPORTED -> R.string.status_unsupported
}
