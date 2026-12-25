package net.mcreator.justspicing.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.TamableAnimal;

import net.mcreator.justspicing.trigger.JustSpicingModTriggers;

@Mixin(TamableAnimal.class)
public class TamableAnimalMixin {
	@Inject(method = "tame", at = @At("RETURN"))
	private void onTame(Player player, CallbackInfo callback) {
		JustSpicingModTriggers.fireTamed((TamableAnimal) (Object) this, player);
	}
}