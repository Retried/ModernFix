package org.embeddedt.modernfix.forge.recipe;

import it.unimi.dsi.fastutil.Hash;
import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
import net.minecraft.world.item.ItemStack;

import java.util.Objects;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * @author embeddedt (original inspiration from Uncandango's AllTheLeaks mod)
 */
public class IngredientValueDeduplicator {
    private static final ObjectOpenCustomHashSet<Ingredient.ItemValue> VALUES = new ObjectOpenCustomHashSet<>(new Hash.Strategy<>() {
        @Override
        public int hashCode(Ingredient.ItemValue o) {
            return o == null ? 0 : (31 * System.identityHashCode(o.item.getItem()) + Objects.hashCode(o.item.getTag()));
        }

        @Override
        public boolean equals(Ingredient.ItemValue a, Ingredient.ItemValue b) {
            return a == b || a != null && b != null && ItemStack.isSameItemSameTags(a.item, b.item) && a.item.getCount() == b.item.getCount();
        }
    });

    public static Ingredient.Value deduplicate(Ingredient.Value value) {
        if (value.getClass() == Ingredient.ItemValue.class) {
            synchronized (VALUES) {
                return VALUES.addOrGet((Ingredient.ItemValue)value);
            }
        } else {
            return value;
        }
    }
}
