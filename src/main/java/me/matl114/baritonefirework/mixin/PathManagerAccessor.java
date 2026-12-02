package me.matl114.baritonefirework.mixin;

import baritone.process.elytra.ElytraBehavior;
import baritone.process.elytra.NetherPath;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = ElytraBehavior.PathManager.class, remap = false)
public interface PathManagerAccessor {
    @Accessor("a")
    NetherPath slimefunhelper$getPath();

    @Accessor("c")
    int slimefunhelper$getNear();

    @Invoker("a")
    void slimefunhelper$tick();

    @Invoker("b")
    void slimefunhelper$clear();
}
