package com.guliguli.rpg.entities.player;

import com.guliguli.rpg.entities.Entity;
import com.guliguli.rpg.utilities.GameUtilities;

public class Player extends Entity {
    protected double critRate;
    protected double critDamage;

    public Player (String name, int baseMaxHP, int baseAttack, int baseDefense, double critRate, double critDamage) {
        super(name, 1, baseMaxHP, baseAttack, baseDefense);
        this.critRate = critRate;
        this.critDamage = critDamage;
    }

    public double getCritRate () {
        return this.critRate;
    }

    public double getCritDamage () {
        return this.critDamage;
    }

    @Override
    // Only player can crit
    public void attack(Entity target) {
        double reduction = target.damageReductionPercentage(this);
        double baseDamage = this.attack;

        double damageAfterReduction = baseDamage * (1 - reduction);

        double finalDamageDouble = damageAfterReduction;
        boolean isCrit = false;

        // Check if the attack was a crit
        if (GameUtilities.RNG.nextDouble() <= this.critRate) {
            finalDamageDouble = finalDamageDouble * (1 + this.critDamage);
            isCrit = true;
        }

        int finalDamage = (int) finalDamageDouble;
        if (finalDamage < 0) {
            finalDamage = 0;
        }

        System.out.println(this.name + " tấn công " + target.getName());
        if (isCrit) {
            System.out.println("Bạo kích!");
        } else {
            System.out.println();
        }
        
        target.takeDamage(finalDamage);
    }
}
