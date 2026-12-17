package net.jahus.enchantedbookstack;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

@Mod(EnchantedBookStack.MOD_ID)
public class EnchantedBookStack {
	public static int ENCHANTED_BOOK_MAX_STACK_SIZE = 16;

	public static final String MOD_ID = "enchantedbookstack";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public EnchantedBookStack(IEventBus modBus) {
		modBus.addListener(this::onModifyDefaultComponents);
	}

	private void onModifyDefaultComponents(ModifyDefaultComponentsEvent event) {
		event.modify(Items.ENCHANTED_BOOK, (components, context, item) ->
				components.set(DataComponents.MAX_STACK_SIZE, ENCHANTED_BOOK_MAX_STACK_SIZE));
		LOGGER.info("Enchanted books are now stackable (%d)!".formatted(ENCHANTED_BOOK_MAX_STACK_SIZE));
	}
}
