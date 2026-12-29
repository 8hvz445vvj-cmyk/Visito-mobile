package cz.vistio.data

import cz.vistio.domain.IntegrationStatus
import cz.vistio.domain.Provider
import cz.vistio.domain.ProviderId
import cz.vistio.domain.ProviderInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ContentRepositoryTest {
    private val fake = object : Provider {
        override val info = ProviderInfo(ProviderId.CT, "ČT", IntegrationStatus.PARTIAL)
    }

    @Test
    fun exposesProviderInfo() {
        assertEquals(listOf(fake.info), ContentRepository(listOf(fake)).providerInfos())
    }

    @Test
    fun noInventedContent() {
        assertTrue(ContentRepository(listOf(fake)).homeRows().isEmpty())
    }
}
