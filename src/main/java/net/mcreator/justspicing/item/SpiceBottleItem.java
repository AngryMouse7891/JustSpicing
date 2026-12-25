package net.mcreator.justspicing.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;

public class SpiceBottleItem extends Item {
	public SpiceBottleItem() {
		super(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE));
	}
}