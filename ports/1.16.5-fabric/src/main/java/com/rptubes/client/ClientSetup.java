package com.rptubes.client;

import com.rptubes.registry.ModBlockEntities;
import com.rptubes.blockentity.PneumaticTubeBlockEntity;
import com.rptubes.registry.ModBlocks;
import com.rptubes.registry.ModItems;
import com.rptubes.tube.DyeHelper;
import com.rptubes.tube.PaintColors;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import com.rptubes.registry.ModMenus;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendereregistry.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.screenhandler.v1.ScreenRegistry;
import net.minecraft.client.renderer.RenderType;

public final class ClientSetup {
    private ClientSetup() {
    }

    public static void init() {
        ScreenRegistry.register(ModMenus.ALLOY_FURNACE, AlloyFurnaceScreen::new);
        ScreenRegistry.register(ModMenus.FILTER, FilterScreen::new);
        ScreenRegistry.register(ModMenus.EJECTOR, EjectorScreen::new);
        ScreenRegistry.register(ModMenus.DEPLOYER, DeployerScreen::new);
        ScreenRegistry.register(ModMenus.BUFFER, BufferScreen::new);
        ScreenRegistry.register(ModMenus.ITEM_DETECTOR, ItemDetectorScreen::new);
        ScreenRegistry.register(ModMenus.RELAY, RelayScreen::new);
        ScreenRegistry.register(ModMenus.RETRIEVER, RetrieverScreen::new);
        ScreenRegistry.register(ModMenus.REGULATOR, RegulatorScreen::new);
        ScreenRegistry.register(ModMenus.SORTING_MACHINE, SortingMachineScreen::new);
        ScreenRegistry.register(ModMenus.AUTO_CRAFTING_TABLE, AutoCraftingTableScreen::new);
        ScreenRegistry.register(ModMenus.ACT_MK2, AutoCraftingTableMk2Screen::new);
        ScreenRegistry.register(ModMenus.RETRIEVULATOR, RetrievulatorScreen::new);
        ScreenRegistry.register(ModMenus.BATTERY_BOX, BatteryBoxScreen::new);

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PNEUMATIC_TUBE, RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.REDSTONE_TUBE, RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.RESTRICTION_TUBE, RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MAG_TUBE, RenderType.cutout());

        BlockEntityRendererRegistry.INSTANCE.register(ModBlockEntities.PNEUMATIC_TUBE, TubeItemRenderer::new);
        BlockEntityRendererRegistry.INSTANCE.register(ModBlockEntities.REDSTONE_TUBE, TubeItemRenderer::new);
        BlockEntityRendererRegistry.INSTANCE.register(ModBlockEntities.RESTRICTION_TUBE, TubeItemRenderer::new);
        BlockEntityRendererRegistry.INSTANCE.register(ModBlockEntities.MAG_TUBE, TubeItemRenderer::new);

        ColorProviderRegistry.BLOCK.register((state, world, pos, tint) -> {
            boolean mag = state.getBlock() instanceof com.rptubes.block.MagTubeBlock;
            if (world == null || pos == null) {
                return PaintColors.tubeTint(0, mag);
            }
            net.minecraft.world.level.block.entity.BlockEntity te = world.getBlockEntity(pos);
            if (te instanceof PneumaticTubeBlockEntity) {
                return PaintColors.tubeTint(((PneumaticTubeBlockEntity) te).getPaintColor(), mag);
            }
            return PaintColors.tubeTint(0, mag);
        }, ModBlocks.PNEUMATIC_TUBE, ModBlocks.REDSTONE_TUBE, ModBlocks.RESTRICTION_TUBE, ModBlocks.MAG_TUBE);

        ColorProviderRegistry.ITEM.register((stack, tint) -> PaintColors.tubeTint(DyeHelper.readPaint(stack),
                        stack.getItem() == ModItems.MAG_TUBE),
                ModItems.PNEUMATIC_TUBE, ModItems.REDSTONE_TUBE, ModItems.RESTRICTION_TUBE, ModItems.MAG_TUBE);
    }
}
