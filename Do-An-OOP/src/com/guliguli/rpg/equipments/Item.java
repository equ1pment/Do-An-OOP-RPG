package com.guliguli.rpg.equipments;
import com.guliguli.rpg.utilities.Rarity;

public abstract class Item {
    private static long nextId = 0;
    protected long id;
    
    private String name;
    private Rarity rarity;

    protected Item (String name, Rarity rarity) {
        this.id = nextId++;

        this.name = name;
        this.rarity = rarity;
    }

    public String getName () {
        return this.name;
    }

    public Rarity getRarity () {
        return this.rarity;
    }
    
}