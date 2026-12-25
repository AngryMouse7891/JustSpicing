package net.mcreator.justspicing.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class SpicedRawBeefItem extends Item {
	public SpicedRawBeefItem() {
		super(new Item.Properties().food((new FoodProperties.Builder()).nutrition(4).saturationModifier(2f).build()));
	}
}