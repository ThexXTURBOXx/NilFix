package de.femtopedia.nil125fix.secretrooms.fixrenderer;

import de.femtopedia.nil125fix.MiniPlusTransformer;
import nilloader.api.lib.asm.tree.LabelNode;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("com.github.AbrarSyed.SecretRooms.mod_SecretRooms")
public class mod_SecretRoomsTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("onPacketData(Lnet/minecraft/src/NetworkManager;Ljava/lang/String;[B)V")
    public void fixPacketRead(PatchContext ctx) {
        LabelNode Lskip = new LabelNode();

        ctx.search(
                INVOKEVIRTUAL("java/io/DataInputStream", "readChar", "()C")
        ).jumpBefore();
        ctx.searchBackward(
                INVOKEVIRTUAL("java/io/DataInputStream", "readInt", "()I")
        ).jumpBefore();
        ctx.add(
                INVOKEVIRTUAL("java/io/DataInputStream", "readUTF", "()Ljava/lang/String;"),
                GOTO(Lskip)
        );

        ctx.search(
                INVOKESPECIAL("java/lang/String", "<init>", "([C)V")
        ).jumpAfter();
        ctx.add(
                Lskip
        );
    }

}
