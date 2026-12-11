package de.femtopedia.nil147fix.nei.compareitemswithnbt;

import de.femtopedia.nil147fix.MiniPlusTransformer;
import net.minecraft.src.ItemStack;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("codechicken.nei.NEIServerUtils")
public class NEIServerUtilsTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("areStacksSameType(Lnet/minecraft/src/ItemStack;Lnet/minecraft/src/ItemStack;)Z")
    public void compareAlsoNBT(PatchContext ctx) {
        ctx.jumpToStart();

        ctx.add(
                ALOAD(0),
                ALOAD(1),
                INVOKESTATIC(hooks(), "areStacksSame",
                        "(Lnet/minecraft/src/ItemStack;Lnet/minecraft/src/ItemStack;)Z"),
                IRETURN()
        );
    }

    public static class Hooks {

        public static boolean areStacksSame(ItemStack stack1, ItemStack stack2) {
            return stack1 != null && stack2 != null
                    ? stack1.itemID == stack2.itemID
                      && (!stack2.getHasSubtypes() || stack2.getItemDamage() == stack1.getItemDamage())
                      && ItemStack.areItemStackTagsEqual(stack2, stack1)
                      && stack1.isStackable()
                    : stack1 == stack2;
        }

    }

}
