package net.jahus.enchantedbookstack.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Vanilla assumes enchanted books never stack: it would consume the whole stack. */
@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
	@Shadow
	private int repairItemCountCost;

	@Inject(method = "createResult", at = @At("RETURN"))
	private void enchantedBookStack$guardStacks(CallbackInfo ci) {
		AnvilMenu self = (AnvilMenu) (Object) this;
		ItemStack input = self.getSlot(0).getItem();
		ItemStack addition = self.getSlot(1).getItem();
		if (input.is(Items.ENCHANTED_BOOK) && input.getCount() > 1 && !addition.isEmpty()) {
			// one addition must not upgrade a whole stack
			self.getSlot(2).set(ItemStack.EMPTY);
		} else if (addition.is(Items.ENCHANTED_BOOK) && addition.getCount() > 1) {
			// onTake then shrinks the stack by 1
			this.repairItemCountCost = 1;
		}
	}
}
