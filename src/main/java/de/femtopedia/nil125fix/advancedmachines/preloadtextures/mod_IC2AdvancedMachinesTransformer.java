package de.femtopedia.nil125fix.advancedmachines.preloadtextures;

import de.femtopedia.nil125fix.MiniPlusTransformer;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("mod_IC2AdvancedMachines")
public class mod_IC2AdvancedMachinesTransformer extends MiniPlusTransformer {

    @Patch.Method.AffectsControlFlow
    @Patch.Method("load()V")
    public void preloadTextures(PatchContext ctx) {
        ctx.search(
                LDC("ic2/sprites/block_advmachine.png")
        ).jumpAfter();
        ctx.add(
                POP(),
                LDC("/ic2/sprites/block_advmachine.png")
        );

        ctx.search(
                LDC("ic2/sprites/refinedIronDust.png")
        ).jumpAfter();
        ctx.add(
                POP(),
                LDC("/ic2/sprites/refinedIronDust.png")
        );
    }

}
