package dev.hybridlabs.example.fabric

import dev.hybridlabs.example.ExampleMod
import net.fabricmc.api.ModInitializer

object ExampleModFabric : ModInitializer {
    override fun onInitialize() {
        ExampleMod.init()
    }
}
