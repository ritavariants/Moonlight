package net.mehvahdjukaar.moonlight.core.mixins;

import com.mojang.blaze3d.platform.Lighting;
import net.mehvahdjukaar.moonlight.core.MoonlightClient;
import net.mehvahdjukaar.moonlight.core.mixins.accessor.LightingAccessor;
import net.minecraft.world.level.CardinalLighting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Lighting.class)
public abstract class LightingMixin {

    @Inject(method = "updateLevel", at = @At("RETURN"))
    private void moonlight$applyShadeFix(CardinalLighting.Type type, CallbackInfo ci) {
        if (MoonlightClient.isShadeFixLevelActive()) {
            ((LightingAccessor) (Object) this).moonlight$updateBuffer(Lighting.Entry.LEVEL,
                    MoonlightClient.NEW_L_0, MoonlightClient.NEW_L_1);
        }
    }
}
