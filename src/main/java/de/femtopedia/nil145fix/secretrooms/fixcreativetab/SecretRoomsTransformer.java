package de.femtopedia.nil145fix.secretrooms.fixcreativetab;

import cpw.mods.fml.common.registry.LanguageRegistry;
import de.femtopedia.nil145fix.MiniPlusTransformer;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("com.github.AbrarSyed.SecretRooms.SecretRooms")
public class SecretRoomsTransformer extends MiniPlusTransformer {

    @Patch.Method("load(Lcpw/mods/fml/common/event/FMLPreInitializationEvent;)V")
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
