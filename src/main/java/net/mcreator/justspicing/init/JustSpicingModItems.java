/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.justspicing.init;

import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.justspicing.item.SpicedRawBeefItem;
import net.mcreator.justspicing.item.SpicedCookBeefItem;
import net.mcreator.justspicing.item.SpiceBottleItem;
import net.mcreator.justspicing.JustSpicingMod;

import java.util.function.Supplier;

public class JustSpicingModItems {
	public static final Item SPICED_RAW_BEEF = register("spiced_raw_beef", SpicedRawBeefItem::new);
	public static final Item SPICED_COOK_BEEF = register("spiced_cook_beef", SpicedCookBeefItem::new);
	public static final Item SPICE_BOTTLE = register("spice_bottle", SpiceBottleItem::new);

	/**
	* Forces the initialization of this class, which performs the actual item registration.
	*/
	public static void load() {
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static Item register(String name, Supplier<Item> supplier) {
		return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(JustSpicingMod.MODID, name), supplier.get());
	}
}