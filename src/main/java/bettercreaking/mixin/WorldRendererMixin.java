package bettercreaking.mixin;

import bettercreaking.Client;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @WrapOperation(method = "method_62215", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/SkyRendering;renderCelestialBodies(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;FIFF)V"))
    private void renderCelestialBodies(SkyRendering instance, MatrixStack matrices, VertexConsumerProvider.Immediate vertexConsumers, float rot, int phase, float alpha, float starBrightness, Operation<Void> original) {
        if(Client.paleness < 1F) original.call(instance, matrices, vertexConsumers, rot, phase, 1 - Client.paleness, starBrightness * (1 - Client.paleness));
    }

    @WrapOperation(method = "method_62215", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/SkyRendering;renderGlowingSky(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;FI)V"))
    private void isSunRisingOrSetting(SkyRendering instance, MatrixStack matrices, VertexConsumerProvider.Immediate vertexConsumers, float angleRadians, int color, Operation<Void> original) {
        original.call(instance, matrices, vertexConsumers, angleRadians, ColorHelper.lerp(Client.paleness, color, 0));
    }
}
