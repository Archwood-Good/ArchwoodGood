package com.alexthw.archwood_good.client;

import com.alexthw.archwood_good.ArchwoodGood;
import com.alexthw.archwood_good.registry.AWGBlockRegistry;
import net.minecraft.client.renderer.Sheets;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

/**
 * Client-only registrations for custom wood rendering.
 */
@EventBusSubscriber(modid = ArchwoodGood.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class AWGClientSetup {

    private AWGClientSetup() {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            Sheets.addWoodType(AWGBlockRegistry.CYAN_ARCHWOOD);
            Sheets.addWoodType(AWGBlockRegistry.PINK_ARCHWOOD);
        });
    }
}
