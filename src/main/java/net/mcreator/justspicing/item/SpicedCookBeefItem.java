package net.mcreator.justspicing.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class SpicedCookBeefItem extends Item {
	public SpicedCookBeefItem() {
		super(new Item.Properties().food((new FoodProperties.Builder()).nutrition(12).saturationModifier(16f).build()));
	}
}