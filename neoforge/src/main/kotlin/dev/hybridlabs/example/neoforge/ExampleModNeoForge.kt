package dev.hybridlabs.example.neoforge

import dev.hybridlabs.example.ExampleMod
import net.neoforged.fml.common.Mod

@Mod(ExampleMod.MOD_ID)
object ExampleModNeoForge {
    init {
        ExampleMod.init()
    }
}
