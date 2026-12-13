package de.femtopedia.nil123fix.nei.fixtooltipcrashes;

import de.femtopedia.nil123fix.MiniPlusTransformer;
import nilloader.api.lib.asm.tree.LabelNode;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("codechicken.nei.NEIUtils")
public class NEIUtilsTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("itemDisplayNameMultiline(Lnet/minecraft/src/ItemStack;Z)Ljava/util/List;")
    public void dontRunTooltipHandlersOnInvalidItems(PatchContext ctx) {
        LabelNode Lskip = new LabelNode();
        LabelNode Lcontinue = new LabelNode();

        PatchContext.SearchResult res = ctx.search(
                GETSTATIC("codechicken/nei/ItemInfo", "tooltipHandlers", "Ljava/util/LinkedList;")
        );
        if (!res.isSuccessful()) return; // Probably in NEI 1.1.x

        res.jumpBefore();
        ctx.add(
                Lskip,
                ALOAD(4),
                LDC("Unnamed"),
                INVOKESTATIC("java/util/Objects", "equals", "(Ljava/lang/Object;Ljava/lang/Object;)Z"),
                IFEQ(Lcontinue),
                ALOAD(2),
                ARETURN(),
                Lcontinue
        );

        ctx.searchBackward(
                ILOAD(1),
                IFEQ(null)
        ).jumpAfter();
        ctx.add(
                ALOAD(4),
                LDC("Unnamed"),
                INVOKESTATIC("java/util/Objects", "equals", "(Ljava/lang/Object;Ljava/lang/Object;)Z"),
                IFNE(Lskip)
        );
    }

}
