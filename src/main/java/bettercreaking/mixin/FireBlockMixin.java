package bettercreaking.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.FireBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireBlock.class)
public class FireBlockMixin {
    @Inject(method = "registerFlammableBlock", at = @At("HEAD"), cancellable = true)
    private void registerFlammableBlock(Block block, int burnChance, int spreadChance, CallbackInfo ci) {
        if(block.getTranslationKey().startsWith("block.minecraft.pale")) ci.cancel();
    }
}
