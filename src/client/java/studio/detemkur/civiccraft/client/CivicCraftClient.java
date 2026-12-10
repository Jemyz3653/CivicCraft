package studio.detemkur.civiccraft.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.NoopRenderer;
import studio.detemkur.civiccraft.CivicCraft;

public final class CivicCraftClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        EntityRenderers.register(net.minecraft.client.core.registries.BuiltInClientRegistries.ENTITY_RENDERER, CivicCraft.SEAT, NoopRenderer::new);
        BlockEntityRenderers.register((net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, CivicCraft.STORAGE, ShelfRenderer::new);
    }
}
