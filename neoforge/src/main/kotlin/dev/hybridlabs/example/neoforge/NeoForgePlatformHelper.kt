package dev.hybridlabs.example.neoforge

import dev.hybridlabs.example.platform.PlatformHelper
import net.neoforged.fml.loading.LoadingModList

class NeoForgePlatformHelper : PlatformHelper {
    override val platformName = "NeoForge"

    override fun isModLoaded(modId: String) = LoadingModList.get().getModFileById(modId) != null
}
