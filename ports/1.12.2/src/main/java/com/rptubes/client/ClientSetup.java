package com.rptubes.client;

import com.rptubes.RPTubes;
import com.rptubes.blockentity.AcceleratorBlockEntity;
import com.rptubes.blockentity.MagTubeBlockEntity;
import com.rptubes.blockentity.PneumaticTubeBlockEntity;
import com.rptubes.blockentity.RedstoneTubeBlockEntity;
import com.rptubes.blockentity.RestrictionTubeBlockEntity;
import com.rptubes.registry.ModBlocks;
import com.rptubes.registry.ModItems;
import com.rptubes.tube.PaintColors;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = RPTubes.MOD_ID, value = Side.CLIENT)
public final class ClientSetup {
    private ClientSetup() {
    }

    @SubscribeEvent
    public static void onModelRegistry(ModelRegistryEvent event) {
        item(ModItems.BRASS_INGOT.get());
        item(ModItems.SCREWDRIVER.get());
        item(ModItems.TIN_INGOT.get());
        item(ModItems.COPPER_INGOT.get());
        item(ModItems.TIN_ORE.get());
        item(ModItems.COPPER_ORE.get());
        item(ModItems.ALLOY_FURNACE.get());
        item(ModItems.TRANSPOSER.get());
        item(ModItems.FILTER.get());
        item(ModItems.EJECTOR.get());
        item(ModItems.BLOCK_BREAKER.get());
        item(ModItems.DEPLOYER.get());
        item(ModItems.BUFFER.get());
        item(ModItems.ITEM_DETECTOR.get());
        item(ModItems.RELAY.get());
        item(ModItems.RETRIEVER.get());
        item(ModItems.REGULATOR.get());
        item(ModItems.SORTING_MACHINE.get());
        item(ModItems.IGNITER.get());
        item(ModItems.AUTO_CRAFTING_TABLE.get());
        item(ModItems.ACT_MK2.get());
        item(ModItems.PNEUMATIC_TUBE.get());
        item(ModItems.REDSTONE_TUBE.get());
        item(ModItems.RESTRICTION_TUBE.get());
        item(ModItems.MAG_TUBE.get());
        item(ModItems.ACCELERATOR.get());
        item(ModItems.RETRIEVULATOR.get());
        item(ModItems.SOLAR_PANEL.get());
        item(ModItems.THERMOPILE.get());
        item(ModItems.BATTERY_BOX.get());
        item(ModItems.BATTERY.get());

        ClientRegistry.bindTileEntitySpecialRenderer(PneumaticTubeBlockEntity.class, new TubeItemRenderer<>());
        ClientRegistry.bindTileEntitySpecialRenderer(RedstoneTubeBlockEntity.class, new TubeItemRenderer<>());
        ClientRegistry.bindTileEntitySpecialRenderer(RestrictionTubeBlockEntity.class, new TubeItemRenderer<>());
        ClientRegistry.bindTileEntitySpecialRenderer(MagTubeBlockEntity.class, new TubeItemRenderer<>());
        ClientRegistry.bindTileEntitySpecialRenderer(AcceleratorBlockEntity.class, new TubeItemRenderer<>());
    }

    @SubscribeEvent
    public static void onBlockColors(ColorHandlerEvent.Block event) {
        event.getBlockColors().registerBlockColorHandler((state, world, pos, tint) -> {
            boolean mag = state.getBlock() instanceof com.rptubes.block.MagTubeBlock;
            if (world == null || pos == null) {
                return PaintColors.tubeTint(0, mag);
            }
            Object te = com.rptubes.tube.TubeAccess.connectable(world.getTileEntity(pos));
            if (te instanceof PneumaticTubeBlockEntity) {
                return PaintColors.tubeTint(((PneumaticTubeBlockEntity) te).getPaintColor(), mag);
            }
            return PaintColors.tubeTint(0, mag);
        }, ModBlocks.PNEUMATIC_TUBE.get(), ModBlocks.REDSTONE_TUBE.get(), ModBlocks.RESTRICTION_TUBE.get(),
                ModBlocks.MAG_TUBE.get());
    }

    @SubscribeEvent
    public static void onItemColors(ColorHandlerEvent.Item event) {
        event.getItemColors().registerItemColorHandler((stack, tint) -> {
            boolean mag = stack.getItem() == ModItems.MAG_TUBE.get();
            if (stack.hasTagCompound()) {
                return PaintColors.tubeTint(stack.getTagCompound().getByte("pCol"), mag);
            }
            return PaintColors.tubeTint(0, mag);
        }, ModItems.PNEUMATIC_TUBE.get(), ModItems.REDSTONE_TUBE.get(), ModItems.RESTRICTION_TUBE.get(),
                ModItems.MAG_TUBE.get());
    }

    private static void item(Item item) {
        ModelLoader.setCustomModelResourceLocation(item, 0,
                new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
}
