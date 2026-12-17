package net.jahus.enchantedbookstack.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BundleContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla clients cap enchanted books at stack size 1:
 * a bundle containing a larger stack fails to deserialize there
 * and crashes the render thread.
 * Keep bundles vanilla-compatible: never store a stacked enchanted book,
 * and never let two books merge into one inside a bundle.
 */
@Mixin(BundleContents.class)
public abstract class BundleContentsMixin {
    @Inject(method = "canItemBeInBundle", at = @At("RETURN"), cancellable = true)
    private static void enchantedBookStack$denyStackedBooks(ItemStack itemToAdd, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue() && itemToAdd.is(Items.ENCHANTED_BOOK) && itemToAdd.getCount() > 1) {
            cir.setReturnValue(false);
        }
    }

    @Mixin(BundleContents.Mutable.class)
    public static abstract class MutableMixin {
        @Inject(method = "findStackIndexWithinRange", at = @At("HEAD"), cancellable = true)
        private void enchantedBookStack$neverMergeBooks(ItemStack itemsToAdd, int minInclusive, int maxExclusive, CallbackInfoReturnable<Integer> cir) {
            if (itemsToAdd.is(Items.ENCHANTED_BOOK)) {
                cir.setReturnValue(-1);
            }
        }
    }
}
