package de.femtopedia.nil147fix.secretrooms.fixcreativetab;

import cpw.mods.fml.common.registry.LanguageRegistry;
import de.femtopedia.nil147fix.MiniPlusTransformer;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("com.github.AbrarSyed.SecretRooms.common.SecretRooms")
public class SecretRoomsTransformer extends MiniPlusTransformer {

    @Patch.Method("load(Lcpw/mods/fml/common/event/FMLInitializationEvent;)V")
    public void addTabTranslation(PatchContext ctx) {
        ctx.jumpToLastReturn();

        ctx.add(
                INVOKESTATIC(hooks(), "addTabTranslation", "()V")
        );
    }

    public static class Hooks {

        public static void addTabTranslation() {
            LanguageRegistry.instance().addStringLocalization("itemGroup.Secret Items", "en_US", "Secret Items");
        }

    }

}
