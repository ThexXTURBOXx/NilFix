package de.femtopedia.nil147fix.florasoma.fixbushrenderer;

import de.femtopedia.nil147fix.MiniPlusTransformer;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("florasoma.crops.client.BerryRender")
public class BerryRenderTransformer extends MiniPlusTransformer {

    @Patch.Method("<init>()V")
    public void propagateRenderId(PatchContext ctx) {
        ctx.jumpToLastReturn();

        ctx.add(
                ALOAD(0),
                GETFIELD("florasoma/crops/client/BerryRender", "berryModelID", "I"),
                PUTSTATIC("florasoma/crops/FloraCrops", "berryModelID", "I")
        );
    }

}
