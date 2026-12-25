package net.mcreator.justspicing.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.Minecraft;

import net.mcreator.justspicing.trigger.JustSpicingModTriggers;

@Mixin(Minecraft.class)
public class MinecraftUseItemMixin {
	@Shadow
	public LocalPlayer player;

	@Inject(method = "startUseItem", at = @At("HEAD"))
	private void onStartUseItem(CallbackInfo callback) {
		if (this.player != null && this.player.getMainHandItem().isEmpty())
			JustSpicingModTriggers.fireRightClickEmptyHand(this.player);
	}
}