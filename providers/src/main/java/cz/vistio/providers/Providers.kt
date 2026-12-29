package cz.vistio.providers

import cz.vistio.domain.IntegrationStatus
import cz.vistio.domain.Provider
import cz.vistio.domain.ProviderId
import cz.vistio.domain.ProviderInfo

// Žádný z modulů zatím nepřistupuje k síti. Obsah ani přehrávání
// nepřidáme bez povolené cesty od provozovatele.

class NovaProvider : Provider {
    override val info = ProviderInfo(ProviderId.NOVA, "TV Nova", IntegrationStatus.REQUIRES_PERMISSION)
}

class PrimaProvider : Provider {
    override val info = ProviderInfo(ProviderId.PRIMA, "Prima+", IntegrationStatus.REQUIRES_PERMISSION)
}

class IPlayerProvider : Provider {
    override val info = ProviderInfo(ProviderId.CT, "ČT iVysílání", IntegrationStatus.REQUIRES_PERMISSION)
}

fun allProviders(): List<Provider> = listOf(NovaProvider(), PrimaProvider(), IPlayerProvider())
