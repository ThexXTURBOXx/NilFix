package de.femtopedia.nil145fix.secretrooms.fixrenderer;

import de.femtopedia.nil145fix.MiniPlusTransformer;
import nilloader.api.lib.asm.tree.LabelNode;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("com.github.AbrarSyed.SecretRooms.TileEntityCamo")
public class TileEntityCamoTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("l()Lnet/minecraft/src/Packet;")
    public void fixPacketWrite(PatchContext ctx) {
        LabelNode Lskip = new LabelNode();

        ctx.search(
                INVOKEVIRTUAL("com/github/AbrarSyed/SecretRooms/TileEntityCamo", "getTexturePath",
                        "()Ljava/lang/String;")
        ).jumpAfter();
        ctx.add(
                INVOKEVIRTUAL("java/io/DataOutputStream", "writeUTF", "(Ljava/lang/String;)V"),
                GOTO(Lskip)
        );

        ctx.search(
                INVOKEVIRTUAL("java/io/DataOutputStream", "writeChars", "(Ljava/lang/String;)V")
        ).jumpAfter();
        ctx.add(
                Lskip
        );
    }

}
