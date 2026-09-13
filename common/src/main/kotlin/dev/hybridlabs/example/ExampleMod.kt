package dev.hybridlabs.example

import dev.hybridlabs.example.platform.Services
import org.slf4j.Logger
import org.slf4j.LoggerFactory

// Loader-independent code. Each loader's entrypoint calls init().
object ExampleMod {
    const val MOD_ID = "example_mod"

    @JvmField
    val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)

    fun init() {
        LOGGER.info("Hello from {} on {}", MOD_ID, Services.PLATFORM.platformName)
    }
}
