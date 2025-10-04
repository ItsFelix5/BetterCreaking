package bettercreaking;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class Client implements ClientModInitializer {
    public static final MinecraftClient client = MinecraftClient.getInstance();
    public static float paleness = 0F;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.START_WORLD_TICK.register(world -> {
            if(world.getBiome(client.player.getBlockPos()).matchesId(Identifier.ofVanilla("pale_garden"))) {
                paleness = Math.min(paleness + 0.02f, 1F);
            } else paleness = Math.max(paleness - 0.02f, 0F);
        });
    }
}
