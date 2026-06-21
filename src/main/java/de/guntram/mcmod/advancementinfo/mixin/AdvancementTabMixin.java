package de.guntram.mcmod.advancementinfo.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import de.guntram.mcmod.advancementinfo.AdvancementInfo;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.advancements.AdvancementTab;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static de.guntram.mcmod.advancementinfo.AdvancementInfo.config;

@Mixin(AdvancementTab.class)
public class AdvancementTabMixin {

    @Shadow
    @Final
    private AdvancementsScreen screen;

    private int currentInfoWidth;

    @Inject(method = "drawContents", at = @At("HEAD"))
    private void updateLayout(GuiGraphics guiGraphics, int i, int j, CallbackInfo ci) {
        if (screen != null) {
            currentInfoWidth = config.infoWidth.calculate(screen.width);
        }
    }

    // Modify ALL 234 constants in the entire class (not just specific methods)
    @ModifyConstant(method="*", constant=@Constant(intValue = 234), require = 0)
    private int modifyAll234(int orig) {
        return screen.width - config.marginX * 2 - 2 * 9 - currentInfoWidth;
    }

    // Modify ALL 113 constants in the entire class
    @ModifyConstant(method="*", constant=@Constant(intValue = 113), require = 0)
    private int modifyAll113(int orig) {
        return screen.height - config.marginY * 2 - 3 * 9;
    }

    // Origin positioning
    @ModifyConstant(method = "drawContents", constant = @Constant(intValue = 117), require = 1)
    private int getAdvTreeXOrig(int orig) {
        return screen.width / 2 - config.marginX - currentInfoWidth / 2;
    }

    @ModifyConstant(method = "drawContents", constant = @Constant(intValue = 56), require = 1)
    private int getAdvTreeYOrig(int orig) {
        return screen.height / 2 - config.marginY;
    }

    // Texture repeats
    @ModifyConstant(method = "drawContents", constant = @Constant(intValue = 15), require = 1)
    private int getXTextureRepeats(int orig) {
        return (screen.width - config.marginX * 2 - currentInfoWidth) / 16 + 1;
    }

    @ModifyConstant(method = "drawContents", constant = @Constant(intValue = 8), require = 1)
    private int getYTextureRepeats(int orig) {
        return (screen.height - config.marginY * 2) / 16 + 1;
    }

    @Inject(method = "drawTooltips", at = @At("HEAD"))
    private void forgetMouseOver(GuiGraphics guiGraphics, int i, int j, int k, int l, CallbackInfo ci) {
        AdvancementInfo.mouseOver = null;
    }
}