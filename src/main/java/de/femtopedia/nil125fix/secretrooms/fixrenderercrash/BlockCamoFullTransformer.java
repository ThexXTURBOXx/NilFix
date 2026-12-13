package de.femtopedia.nil125fix.secretrooms.fixrenderercrash;

import de.femtopedia.nil125fix.MiniPlusTransformer;
import nilloader.api.lib.asm.tree.LabelNode;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("com.github.AbrarSyed.SecretRooms.BlockCamoFull")
public class BlockCamoFullTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("getLightValue(Lnet/minecraft/src/IBlockAccess;III)I")
    public void addInstanceOf(PatchContext ctx) {
        LabelNode Lcontinue = new LabelNode();

        ctx.search(
                CHECKCAST("com/github/AbrarSyed/SecretRooms/TileEntityCamoFull")
        ).jumpBefore();

        ctx.add(
                DUP(),
                INSTANCEOF("com/github/AbrarSyed/SecretRooms/TileEntityCamoFull"),
                IFNE(Lcontinue),
                POP(),
                ACONST_NULL(),
                Lcontinue
        );
    }

}
