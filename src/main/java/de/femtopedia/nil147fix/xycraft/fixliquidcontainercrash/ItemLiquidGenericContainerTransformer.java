package de.femtopedia.nil147fix.xycraft.fixliquidcontainercrash;

import de.femtopedia.nil147fix.MiniPlusTransformer;
import nilloader.api.lib.asm.tree.LabelNode;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("soaryn.xycraft.world.item.ItemLiquidGenericContainer")
public class ItemLiquidGenericContainerTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("d(Lnet/minecraft/src/ItemStack;)Ljava/lang/String;")
    public void safeGetStackName(PatchContext ctx) {
        LabelNode LoldCode = new LabelNode();
        LabelNode Lcontinue = new LabelNode();

        ctx.search(
                INVOKESTATIC("soaryn/xycraft/world/item/ItemLiquidGenericContainer", "getLiquidStackAsItem",
                        "(Lnet/minecraft/src/ItemStack;)Lnet/minecraft/src/ItemStack;")
        ).jumpAfter();
        ctx.add(
                DUP(),
                IFNONNULL(LoldCode),
                POP(),
                GOTO(Lcontinue),
                LoldCode
        );

        ctx.search(
                INVOKEVIRTUAL("java/lang/StringBuilder", "toString", "()Ljava/lang/String;")
        ).jumpBefore();
        ctx.add(
                Lcontinue
        );
    }

    @Patch.Method.AffectsControlFlow
    @Patch.Method("getLiquidStackAsItem(Lnet/minecraft/src/ItemStack;)Lnet/minecraft/src/ItemStack;")
    public void safeLoadLiquidStack(PatchContext ctx) {
        ctx.search(
                ASTORE(1)
        ).jumpAfter();

        LabelNode Lcontinue = new LabelNode();

        ctx.add(
                ALOAD(1),
                IFNONNULL(Lcontinue),
                ACONST_NULL(),
                ARETURN(),
                Lcontinue
        );
    }

}
