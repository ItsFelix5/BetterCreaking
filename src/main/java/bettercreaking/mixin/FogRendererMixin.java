package bettercreaking.mixin;

import bettercreaking.Client;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.render.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FogRenderer.class)
public class FogRendererMixin {
    @ModifyReturnValue(method = "getFogColor", at = @At("RETURN"))
    private Vector4f getFogColor(Vector4f original) {
        return original.lerp(new Vector4f(0, 0, 0, 1), Client.paleness);
    }
}
