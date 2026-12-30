package org.wdfeer.evil_beetroot.entity.goal

import net.minecraft.entity.LivingEntity
import net.minecraft.entity.ai.goal.MeleeAttackGoal
import net.minecraft.entity.mob.PathAwareEntity

class LargeEntityMeleeAttackGoal(mob: PathAwareEntity?, speed: Double, pauseWhenMobIdle: Boolean) : MeleeAttackGoal(mob, speed,
    pauseWhenMobIdle
) {
    override fun canAttack(entity: LivingEntity): Boolean {
        val reach = mob.width * 2.0
        return isCooledDown && mob.visibilityCache.canSee(entity) &&
            mob.squaredDistanceTo(entity) <= (reach * reach + entity.width) / 2.0
    }
}
