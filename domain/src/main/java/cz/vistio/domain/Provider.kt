package cz.vistio.domain

/** Poskytovatelé obsahu, se kterými Vistio počítá. */
enum class ProviderId { NOVA, PRIMA, CT }

/** Skutečný stav integrace. Zobrazuje se uživateli v Nastavení. */
enum class IntegrationStatus {
    FULL,
    PARTIAL,
    REQUIRES_PERMISSION,
    UNSUPPORTED,
}

data class ProviderInfo(
    val id: ProviderId,
    val displayName: String,
    val status: IntegrationStatus,
)

/** Modul jednoho poskytovatele. Katalogové funkce přibudou v etapě 4 a 5. */
interface Provider {
    val info: ProviderInfo
}
