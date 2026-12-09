package de.femtopedia.nil147fix.forge.fixserverstates;

import de.femtopedia.nil147fix.MiniPlusTransformer;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("net.minecraft.server.MinecraftServer")
public class MinecraftServerTransformer extends MiniPlusTransformer {

    @Patch.Method("run()V")
    public void forceStopServer(PatchContext ctx) {
        while (true) {
            PatchContext.SearchResult res = ctx.search(
                    INVOKEVIRTUAL("cpw/mods/fml/common/FMLCommonHandler", "handleServerStopped", "()V")
            );
            if (!res.isSuccessful()) break;

            res.jumpAfter();
            ctx.add(
                    ALOAD(0),
                    ICONST_1(),
                    PUTFIELD("net/minecraft/server/MinecraftServer", "serverStopped", "Z")
            );
        }
    }

}
