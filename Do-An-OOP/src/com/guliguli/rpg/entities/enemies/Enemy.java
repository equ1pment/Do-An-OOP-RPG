package com.guliguli.rpg.entities.enemies;

import com.guliguli.rpg.entities.Entity;

public class Enemy extends Entity {

    private int baseXpValue;
    private int xpValue;

    public Enemy (String name, int level, int baseMaxHP, int baseAttack, int baseDefense, int baseXpValue) {
        super(name, level, baseMaxHP, baseAttack, baseDefense);
        
        this.baseXpValue = baseXpValue;
        this.xpValue = calculateXp();
    }

    public int calculateXp () {
        int xpGrowthPerLevel = this.baseXpValue / 2;
        return this.baseXpValue + (this.level - 1) * xpGrowthPerLevel;
    }

    public int getXpValue () {
        return this.xpValue;
    }
}