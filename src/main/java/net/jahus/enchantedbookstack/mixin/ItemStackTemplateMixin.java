package net.jahus.enchantedbookstack.mixin;

import net.jahus.enchantedbookstack.BookComponents;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla clients strict-validate ItemStackTemplate against their own item defaults,
 * where enchanted books max out at 1: a bundled book stack fails to deserialize there
 * and crashes the render thread.
 * Stamp the modded max stack size onto every book template
 * so vanilla clients can validate it.
 * Inventory stacks need no stamp: their sync codec decodes without strict validation.
 */
@Mixin(ItemStackTemplate.class)
public abstract class ItemStackTemplateMixin {
    @Inject(method = "fromStack", at = @At("RETURN"), cancellable = true)
    private static void enchantedBookStack$stampMaxStackSize(ItemStack itemStack, CallbackInfoReturnable<ItemStackTemplate> cir) {
        ItemStackTemplate template = cir.getReturnValue();
        if (template.item().value() != Items.ENCHANTED_BOOK) {
            return;
        }

        DataComponentPatch original = template.components();
        if (original.get(DataComponentMap.EMPTY, DataComponents.MAX_STACK_SIZE) != null) {
            return; // an explicit value wins
        }

        DataComponentPatch.SplitResult split = original.split();
        DataComponentPatch.Builder builder = DataComponentPatch.builder()
                .set(split.added())
                .set(DataComponents.MAX_STACK_SIZE, BookComponents.ENCHANTED_BOOK_MAX_STACK_SIZE);
        for (DataComponentType<?> removed : split.removed()) {
            builder.remove(removed);
        }
        cir.setReturnValue(new ItemStackTemplate(template.item(), template.count(), builder.build()));
    }
}
