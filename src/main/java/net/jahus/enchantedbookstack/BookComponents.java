package net.jahus.enchantedbookstack;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;

public final class BookComponents {
	public static int ENCHANTED_BOOK_MAX_STACK_SIZE = 16;

	public static final DataComponentMap STACK_16 = DataComponentMap.builder()
			.set(DataComponents.MAX_STACK_SIZE, ENCHANTED_BOOK_MAX_STACK_SIZE)
			.build();

	private BookComponents() {}
}
