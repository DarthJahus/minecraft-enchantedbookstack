package net.jahus.enchantedbookstack.mixin;

import net.jahus.enchantedbookstack.BookComponents;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
	@Inject(method = "getComponents", at = @At("RETURN"), cancellable = true)
	private void enchantedBookStack$getComponents(CallbackInfoReturnable<DataComponentMap> cir) {
		ItemStack self = (ItemStack) (Object) this;
		if (!self.is(Items.ENCHANTED_BOOK)) {
			return;
		}
		DataComponentMap original = cir.getReturnValue();
		Integer size = original.get(DataComponents.MAX_STACK_SIZE);
		if (size != null && size == 1) {
			// second argument wins: override the vanilla value of 1
			cir.setReturnValue(DataComponentMap.composite(original, BookComponents.STACK_16));
		}
	}
}
