package bettercreaking.mixin;

import bettercreaking.Client;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ClientWorld.class)
public class ClientWorldMixin {
    @WrapMethod(method = "getCloudsColor")
    private int getCloudsColor(float tickProgress, Operation<Integer> original) {
        return ColorHelper.lerp(Client.paleness, original.call(tickProgress), ColorHelper.fromFloats(1F, 0.0166F, 0.0166F, 0.03F));
    }

    @WrapMethod(method = "getSkyColor")
    private int getSkyColor(Vec3d cameraPos, float tickProgress, Operation<Integer> original) {
        return ColorHelper.lerp(Client.paleness, original.call(cameraPos, tickProgress), 0);
    }
}
