package de.femtopedia.nil147fix.forge.fixserverstates;

import de.femtopedia.nil147fix.MiniPlusTransformer;
import de.femtopedia.nil147fix.PlusTransformer;
import net.minecraft.server.MinecraftServer;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("cpw.mods.fml.common.FMLCommonHandler")
public class FMLCommonHandlerTransformer extends MiniPlusTransformer {

    @Patch.Method.Optional // Does not exist in 1.4.6
    @Patch.Method("handleServerStopped()V")
    public void delayServerStopped(PatchContext ctx) {
        ctx.jumpToLastReturn();

        ctx.add(
                INVOKESTATIC(hooks(), "delayServerStopped", "()V")
        );
    }

    public static class Hooks {

        public static void delayServerStopped() {
            MinecraftServer server = (MinecraftServer) PlusTransformer.getMinecraftServerInstance();
            server.serverStopped = false;
        }

    }

}
