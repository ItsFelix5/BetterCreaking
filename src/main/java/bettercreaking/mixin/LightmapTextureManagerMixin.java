package bettercreaking.mixin;

import bettercreaking.Client;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapTextureManager.class)
public class LightmapTextureManagerMixin {
    @Shadow
    private float flickerIntensity;

    @WrapOperation(method = "update", at = @At(value = "INVOKE", target = "Ljava/lang/Double;floatValue()F", ordinal = 1))
    private float gamma(Double instance, Operation<Float> original) {
        return original.call(instance) - Client.paleness;
    }

    @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/world/ClientWorld;getSkyBrightness(F)F"))
    private float getSkyBrightness(ClientWorld instance, float tickProgress) {
        float g = 1.0F - (MathHelper.cos(instance.getSkyAngle(tickProgress) * MathHelper.TAU) * 2.0F + 0.2F);
        g = (1.0F - MathHelper.clamp(g, 0.0F, 1.0F)) * (1 - Client.paleness);
        g *= 2.0F - (instance.getRainGradient(tickProgress) * instance.getThunderGradient(tickProgress)) * 5.0F / 16.0F;
        return g * 0.8F + 0.2F + (g * 0.2F - 0.2F) * Client.paleness;
    }

    @ModifyConstant(method = "update", constant = @Constant(floatValue = 1.5F))
    private float update(float constant) {
        return 1F + 0.5F - Client.paleness / 2F;
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void tick(CallbackInfo ci) {
        this.flickerIntensity = this.flickerIntensity + (float)((Math.random() - Math.random()) * Math.random() * Math.random() * Client.paleness / 2F);
        this.flickerIntensity *= Client.paleness / 2F;
    }
}
