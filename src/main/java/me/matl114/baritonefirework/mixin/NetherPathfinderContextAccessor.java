package me.matl114.baritonefirework.mixin;

import baritone.process.elytra.NetherPathfinderContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = NetherPathfinderContext.class, remap = false)
public interface NetherPathfinderContextAccessor {
    @Accessor("a")
    Object slimefunhelper$getCullingLock();
}
