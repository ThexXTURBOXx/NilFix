package de.femtopedia.nil147fix.betterdungeons.fixcreativetab;

import cpw.mods.fml.common.registry.LanguageRegistry;
import de.femtopedia.nil147fix.MiniPlusTransformer;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("chocolate.mods.BD.BetterDungeons")
public class BetterDungeonsTransformer extends MiniPlusTransformer {

    @Patch.Method("load(Lcpw/mods/fml/common/event/FMLInitializationEvent;)V")
    public void addTabTranslations(PatchContext ctx) {
        ctx.jumpToLastReturn();

        ctx.add(
                INVOKESTATIC(hooks(), "addTabTranslations", "()V")
        );
    }

    public static class Hooks {

        public static void addTabTranslations() {
            LanguageRegistry.instance().addStringLocalization("itemGroup.Dungeon generators", "en_US",
                    "Dungeon generators");
            LanguageRegistry.instance().addStringLocalization("itemGroup.Adventure items", "en_US",
                    "Adventure items");
        }

    }

}
