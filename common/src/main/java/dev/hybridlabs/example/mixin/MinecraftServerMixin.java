package dev.hybridlabs.example.mixin;

import dev.hybridlabs.example.ExampleMod;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Mixins are written once in common, in Java, and listed in example_mod.mixins.json.
@Mixin(MinecraftServer.class)
public class MinecraftServerMixin {
    @Inject(method = "loadLevel", at = @At("HEAD"))
    private void example_mod$loadLevel(CallbackInfo ci) {
        ExampleMod.LOGGER.info("Loading the level");
    }
}
