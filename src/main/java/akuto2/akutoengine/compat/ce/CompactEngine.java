package akuto2.akutoengine.compat.ce;

import static akuto2.akutoengine.AkutoEngine.*;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import cpw.mods.fml.common.registry.GameRegistry;

public class CompactEngine {

    public static void init() {
        Item engineBlock = GameRegistry.findItem("CompactEngine", "compactengineblock");
        ItemStack engine1 = new ItemStack(engineBlock, 1, 0);
        ItemStack engine2 = new ItemStack(engineBlock, 1, 1);
        ItemStack engine3 = new ItemStack(engineBlock, 1, 2);
        ItemStack engine4 = new ItemStack(engineBlock, 1, 3);
        ItemStack engine5 = new ItemStack(engineBlock, 1, 4);
        GameRegistry.addRecipe(autoEngine2, "e", "w", 'w', engine1, 'e', engineChip);
        GameRegistry.addRecipe(autoEngine3, "e", "w", 'w', engine2, 'e', engineChip);
        GameRegistry.addRecipe(autoEngine4, "e", "w", 'w', engine3, 'e', engineChip);
        GameRegistry.addRecipe(autoEngine5, "e", "w", 'w', engine4, 'e', engineChip);
        GameRegistry.addRecipe(autoEngine6, "e", "w", 'w', engine5, 'e', engineChip);
    }
}
