package bettercreaking;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class Main implements ModInitializer {
    @Override
    public void onInitialize() {
        ResinSensorBlock.init();

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(group -> group.add(ResinSensorBlock.resin_sensor_ITEM));
        Registry.register(Registries.SOUND_EVENT, Identifier.of("bettercreaking", "ambience"),
                SoundEvent.of(Identifier.of("bettercreaking", "ambience")));

    }
}
