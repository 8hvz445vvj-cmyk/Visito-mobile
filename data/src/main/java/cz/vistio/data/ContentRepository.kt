package cz.vistio.data

import cz.vistio.domain.ContentRow
import cz.vistio.domain.Provider
import cz.vistio.domain.ProviderInfo
import cz.vistio.domain.visibleRows

class ContentRepository(private val providers: List<Provider>) {
    fun providerInfos(): List<ProviderInfo> = providers.map { it.info }

    /** Zdroj katalogu přibude v etapě 4. Do té doby nejsou žádné řady. */
    fun homeRows(): List<ContentRow> = visibleRows(emptyList())
}
