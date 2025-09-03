package dev.bscit.no_ice_melt.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import dev.bscit.no_ice_melt.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(IceBlock.class)
public abstract class MixinIceBlock
{
    @Inject(method = "melt", at = @At("HEAD"), cancellable = true)
    public void melt(BlockState pState, Level pLevel, BlockPos pPos, CallbackInfo ci)
    {
        if(Config.enabled)
            ci.cancel();
    }
}
