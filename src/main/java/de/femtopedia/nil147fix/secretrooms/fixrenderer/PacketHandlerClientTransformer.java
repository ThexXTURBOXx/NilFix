package de.femtopedia.nil147fix.secretrooms.fixrenderer;

import de.femtopedia.nil147fix.MiniPlusTransformer;
import nilloader.api.lib.asm.tree.LabelNode;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("com.github.AbrarSyed.SecretRooms.client.PacketHandlerClient")
public class PacketHandlerClientTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("onPacketData(Lnet/minecraft/src/INetworkManager;Lnet/minecraft/src/Packet250CustomPayload;"
                  + "Lcpw/mods/fml/common/network/Player;)V")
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
