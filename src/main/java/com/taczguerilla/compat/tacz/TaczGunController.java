package com.taczguerilla.compat.tacz;

import com.tacz.guns.api.entity.IGunOperator;
import com.tacz.guns.api.entity.ShootResult;
import com.tacz.guns.api.item.builder.GunItemBuilder;
import com.tacz.guns.api.item.IGun;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/** Experimental NPC adapter for the inspected 26.3 TaCZ distribution. */
public final class TaczGunController {
    private final LivingEntity mob;
    private ItemStack drawn;

    public TaczGunController(LivingEntity mob) { this.mob = mob; }

    public int tryFire() {
        IGunOperator operator = IGunOperator.fromLivingEntity(mob);
        ItemStack stack = mob.getMainHandItem();
        if (stack.isEmpty()) {
            stack = GunItemBuilder.create()
                .setId(Identifier.fromNamespaceAndPath("tacz", "ak47"))
                .setAmmoCount(30).setAmmoInBarrel(true).build();
            if (stack.isEmpty()) return 40;
            mob.setItemSlot(EquipmentSlot.MAINHAND, stack);
        }
        if (!(stack.getItem() instanceof IGun)) return 40;
        if (drawn != stack) {
            operator.initialData();
            operator.draw(mob::getMainHandItem);
            drawn = stack;
            return 20;
        }
        operator.aim(true);
        ShootResult result = operator.shoot(mob::getXRot, mob::getYHeadRot);
        return switch (result) {
            case SUCCESS -> 8;
            case NO_AMMO -> { operator.reload(); yield 40; }
            case NEED_BOLT -> { operator.bolt(); yield 10; }
            case NOT_DRAW -> { operator.draw(mob::getMainHandItem); yield 20; }
            default -> 10;
        };
    }

    public void stop() {
        if (drawn != null) IGunOperator.fromLivingEntity(mob).aim(false);
    }
}
