package io.szktas.uef_compat.event;


import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.tracen.umapyoi.events.client.RenderingUmaSoulEvent;
import yesman.epicfight.config.ClientConfig;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class RenderEventHandler {
    @SubscribeEvent
    public static void RenderingUmaSoulEventListen(RenderingUmaSoulEvent.Pre pre) {
        if (!ClientConfig.enableOriginalModel) pre.setCanceled(true);
    }
}
