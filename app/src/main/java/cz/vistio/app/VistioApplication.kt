package cz.vistio.app

import android.app.Application
import cz.vistio.data.ContentRepository
import cz.vistio.providers.allProviders

/** Ručně skládané závislosti. */
class AppContainer {
    val repository = ContentRepository(allProviders())
}

class VistioApplication : Application() {
    val container by lazy { AppContainer() }
}
