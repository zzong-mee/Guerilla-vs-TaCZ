package com.taczguerilla.compat.tacz;

import com.tacz.guns.api.entity.IGunOperator;
import com.tacz.guns.api.entity.ShootResult;
import com.tacz.guns.api.item.builder.GunItemBuilder;
import com.tacz.guns.api.item.IGun;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;

/** Experimental NPC adapter for the inspected 26.3 TaCZ distribution. */
public final class TaczGunController {
    private static final int RESERVE_AMMO = 120;
    private final Mob mob;
    private ItemStack drawn;

    public TaczGunController(Mob mob) { this.mob = mob; }

    public int tryFire() {
        IGunOperator operator = IGunOperator.fromLivingEntity(mob);
        ItemStack stack = mob.getMainHandItem();
        if (stack.isEmpty()) {
            stack = GunItemBuilder.create()
                .setId(Identifier.fromNamespaceAndPath("tacz", "ak47"))
                .setAmmoCount(29).setAmmoInBarrel(true).build();
            if (stack.isEmpty() || !(stack.getItem() instanceof IGun newGun)) return 40;
            newGun.setMaxDummyAmmoAmount(stack, RESERVE_AMMO);
            newGun.setDummyAmmoAmount(stack, RESERVE_AMMO);
            mob.setItemSlot(EquipmentSlot.MAINHAND, stack);
        }
        if (!(stack.getItem() instanceof IGun gun)) return 40;
        mob.setDropChance(EquipmentSlot.MAINHAND, 0.0f);
        if (drawn != stack) {
            operator.initialData();
            operator.draw(mob::getMainHandItem);
            drawn = stack;
            return 20;
        }
        if (operator.getSynReloadState().getStateType().isReloading()) return 5;
        if (gun.getCurrentAmmoCount(stack) == 0 && !gun.hasBulletInBarrel(stack)
                && gun.getDummyAmmoAmount(stack) <= 0) {
            operator.aim(false);
            return 40;
        }
        operator.aim(true);
        ShootResult result = operator.shoot(mob::getXRot, mob::getYHeadRot);
        return switch (result) {
            case SUCCESS -> 8;
            case NO_AMMO -> {
                operator.aim(false);
                if (gun.getDummyAmmoAmount(stack) > 0) operator.reload();
                yield 5;
            }
            case NEED_BOLT -> { operator.bolt(); yield 10; }
            case NOT_DRAW -> { operator.draw(mob::getMainHandItem); yield 20; }
            default -> 10;
        };
    }

    public void stop() {
        if (drawn != null) IGunOperator.fromLivingEntity(mob).aim(false);
    }
}
