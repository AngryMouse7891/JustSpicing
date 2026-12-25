/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.justspicing.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.justspicing.JustSpicingMod;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;

public class JustSpicingModTabs {
	public static final ResourceKey<CreativeModeTab> TAB_JUST_SPICING = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(JustSpicingMod.MODID, "just_spicing"));

	public static void load() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_JUST_SPICING,
				FabricItemGroup.builder().title(Component.translatable("item_group.just_spicing.just_spicing")).icon(() -> new ItemStack(JustSpicingModItems.SPICE_BOTTLE)).displayItems((parameters, tabData) -> {
					tabData.accept(JustSpicingModItems.SPICED_RAW_BEEF);
					tabData.accept(JustSpicingModItems.SPICED_COOK_BEEF);
					tabData.accept(JustSpicingModItems.SPICE_BOTTLE);
				}).build());
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(tabData -> {
			tabData.accept(JustSpicingModItems.SPICED_RAW_BEEF);
			tabData.accept(JustSpicingModItems.SPICED_COOK_BEEF);
		});
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(tabData -> {
			tabData.accept(JustSpicingModItems.SPICE_BOTTLE);
		});
	}
}