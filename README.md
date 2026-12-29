# Vistio

Nezávislá aplikace pro Google TV a telefony s Androidem, která má sjednotit český televizní obsah. Není spojena s TV Nova, Prima ani Českou televizí.

## Stav (etapa 2)
Hotová je kostra aplikace: menu, domovská obrazovka, nastavení s diagnostikou, logo a ikona.
Katalog, vyhledávání, oblíbené, historie a přehrávání zatím hotové nejsou.

## Moduly
| Modul | Obsah |
|---|---|
| `app` | spuštění, navigace, diagnostika |
| `ui` | téma, ovládací prvky, obrazovky |
| `domain` | modely a pravidla |
| `data` | repozitář obsahu |
| `providers` | moduly Nova, Prima+, iVysílání |

Moduly `player` a `storage` přibudou, až budou mít skutečný obsah.

## Sestavení
GitHub Actions (`.github/workflows/build.yml`) po každém nahrání spustí testy, sestaví APK
a zveřejní ho v Releases. Lokálně: `./gradlew :app:assembleRelease` (JDK 17, Android SDK 37).

## Podpis
Bez vlastního klíče se APK podepíše dočasným ladicím klíčem, takže novější sestavení
nepůjde nainstalovat přes starší. Trvalý klíč se nastaví přes GitHub Secrets.
