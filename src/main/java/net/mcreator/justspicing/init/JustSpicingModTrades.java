/*
* MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.justspicing.init;

import org.jetbrains.annotations.NotNull;

import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;

import java.util.Optional;

public class JustSpicingModTrades {
	public static void registerTrades() {
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.BUTCHER, 3, factories -> {
			factories.add(new BasicTrade(new ItemStack(Items.EMERALD, 12), ItemStack.EMPTY, new ItemStack(JustSpicingModItems.SPICE_BOTTLE), 15, 5, 0.05f));
		});
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.BUTCHER, 5, factories -> {
			factories.add(new BasicTrade(new ItemStack(Items.EMERALD, 32), new ItemStack(JustSpicingModItems.SPICED_RAW_BEEF), new ItemStack(JustSpicingModItems.SPICED_COOK_BEEF), 10, 20, 0.05f));
		});
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.FARMER, 2, factories -> {
			factories.add(new BasicTrade(new ItemStack(Items.EMERALD, 10), ItemStack.EMPTY, new ItemStack(JustSpicingModItems.SPICE_BOTTLE), 10, 11, 0.05f));
		});
	}

	private record BasicTrade(ItemStack price, ItemStack price2, ItemStack offer, int maxTrades, int xp, float priceMult) implements VillagerTrades.ItemListing {
		@Override
		public @NotNull MerchantOffer getOffer(Entity entity, RandomSource random) {
			Optional<ItemCost> secondCost = price2.isEmpty() ? Optional.empty() : Optional.of(new ItemCost(price2.getItem(), price2.getCount()));
			return new MerchantOffer(new ItemCost(price.getItem(), price.getCount()), secondCost, offer, maxTrades, xp, priceMult);
		}
	}
}