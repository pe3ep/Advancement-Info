/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.guntram.mcmod.advancementinfo.mixin;

import de.guntram.mcmod.advancementinfo.accessors.AdvancementProgressAccessor;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.Criterion;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AdvancementProgress.class)
public class AdvancementProgressMixin implements AdvancementProgressAccessor {

    @Override
    public Criterion advancement_Info$getCriterion(String name) {
        return null;
    }
}
