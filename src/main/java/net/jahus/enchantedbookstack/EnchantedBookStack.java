package net.jahus.enchantedbookstack;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Items;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;


public class EnchantedBookStack implements ModInitializer {

	public static int ENCHANTED_BOOK_MAX_STACK_SIZE = 16;

	public static final String MOD_ID = "enchanted-book-stack";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		DefaultItemComponentEvents.MODIFY.register(context ->
			context.modify(Items.ENCHANTED_BOOK, builder ->
				builder.set(DataComponents.MAX_STACK_SIZE, ENCHANTED_BOOK_MAX_STACK_SIZE)
			)
		);

		LOGGER.info("Enchanted books are now stackable (%d)!".formatted(ENCHANTED_BOOK_MAX_STACK_SIZE));
	}
}
