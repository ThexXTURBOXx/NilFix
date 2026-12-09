package de.femtopedia.nil147fix.forge.fixserverstates;

import cpw.mods.fml.common.FMLLog;
import cpw.mods.fml.common.LoadController;
import cpw.mods.fml.common.LoaderState;
import de.femtopedia.nil147fix.MiniPlusTransformer;
import nilloader.api.lib.asm.tree.LabelNode;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("cpw.mods.fml.common.LoadController")
public class LoadControllerTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("transition(Lcpw/mods/fml/common/LoaderState;)V")
    public void forceTransitions(PatchContext ctx) {
        ctx.search(
                PUTFIELD("cpw/mods/fml/common/LoadController", "state", "Lcpw/mods/fml/common/LoaderState;")
        ).jumpAfter();

        LabelNode Lcontinue = new LabelNode();

        ctx.add(
                ALOAD(0),
                ALOAD(1),
                INVOKESTATIC(hooks(), "forceStateIfNeeded",
                        "(Lcpw/mods/fml/common/LoadController;Lcpw/mods/fml/common/LoaderState;)Z"),
                IFEQ(Lcontinue),
                RETURN(),
                Lcontinue
        );
    }

    public static class Hooks {

        private static final LoaderState STOPPED;

        static {
            LoaderState stopped = null;
            try {
                stopped = LoaderState.SERVER_STOPPED;
            } catch (Throwable ignored) {
            }
            STOPPED = stopped;
        }

        public static boolean forceStateIfNeeded(LoadController controller, LoaderState desiredState) {
            if (STOPPED != null && desiredState == STOPPED) {
                forceState(controller, desiredState);
                return true;
            }
            return false;
        }

        public static void forceState(LoadController controller, LoaderState desiredState) {
            FMLLog.info("The state engine was in incorrect state %s and forced into state %s. "
                        + "Errors may have been discarded.",
                    controller.state, desiredState);
            controller.state = desiredState;
        }

    }

}
