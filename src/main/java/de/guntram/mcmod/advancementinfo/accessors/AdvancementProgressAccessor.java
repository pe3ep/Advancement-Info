/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.guntram.mcmod.advancementinfo.accessors;

import net.minecraft.advancements.Criterion;

/**
 *
 * @author gbl
 */
public interface AdvancementProgressAccessor {
    public Criterion advancement_Info$getCriterion(String name);
}
