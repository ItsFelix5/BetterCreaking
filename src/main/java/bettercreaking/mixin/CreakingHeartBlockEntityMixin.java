package bettercreaking.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.CreakingHeartBlock;
import net.minecraft.block.entity.CreakingHeartBlockEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CreakingHeartBlockEntity.class)
public class CreakingHeartBlockEntityMixin {
    @WrapOperation(method = {"tick", "getBlockState"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/block/CreakingHeartBlock;isNightAndNatural(Lnet/minecraft/world/World;)Z"))
    private static boolean isNightAndNatural(World world, Operation<Boolean> original, @Local(argsOnly = true) BlockPos pos) {
        return original.call(world) || world.getBiome(pos).matchesId(Identifier.ofVanilla("pale_garden"));
    }
}
