package net.mcreator.justspicing.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ExperienceOrb;

import net.mcreator.justspicing.trigger.JustSpicingModTriggers;

@Mixin(ExperienceOrb.class)
public class ExperienceOrbMixin {
	@Inject(method = "playerTouch", at = @At("HEAD"))
	private void onPlayerTouch(Player player, CallbackInfo callback) {
		JustSpicingModTriggers.firePickupXp(player);
	}
}