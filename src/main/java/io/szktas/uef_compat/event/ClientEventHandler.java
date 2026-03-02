package io.szktas.uef_compat.event;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static io.szktas.uef_compat.client.model.MeshHandler.MESH_MAP;

@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientEventHandler {
    @SubscribeEvent
    public static void OnModelsReload(RegisterClientReloadListenersEvent event) {
        MESH_MAP.clear();
    }
}
