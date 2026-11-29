package com.taczguerilla.ai;

import com.taczguerilla.entity.GuerrillaRiflemanEntity;
import com.taczguerilla.compat.tacz.TaczGunController;
import java.util.EnumSet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

public final class GuerrillaGunAttackGoal extends Goal {
    private final GuerrillaRiflemanEntity mob;
    private final TaczGunController gun;
    private int delay;

    public GuerrillaGunAttackGoal(GuerrillaRiflemanEntity mob) {
        this.mob = mob;
        this.gun = new TaczGunController(mob);
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return target != null && target.isAlive() && !(target instanceof GuerrillaRiflemanEntity);
    }

    @Override
    public boolean canContinueToUse() { return canUse(); }

    @Override
    public boolean requiresUpdateEveryTick() { return true; }

    @Override
    public void start() { delay = 10; }

    @Override
    public void stop() {
        mob.getNavigation().stop();
        gun.stop();
    }

    @Override
    public void tick() {
        LivingEntity target = mob.getTarget();
        if (target == null || !target.isAlive()) return;
        mob.getLookControl().setLookAt(target, 30, 30);
        if (!mob.getSensing().hasLineOfSight(target) || mob.distanceToSqr(target) > 256) {
            mob.getNavigation().moveTo(target, 1.0);
            gun.stop();
            return;
        }
        mob.getNavigation().stop();
        if (delay > 0) { delay--; return; }
        delay = gun.tryFire();
    }
}
