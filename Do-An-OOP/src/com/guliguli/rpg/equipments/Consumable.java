package com.guliguli.rpg.equipments;

import com.guliguli.rpg.utilities.Rarity;
import com.guliguli.rpg.utilities.ConsumableType;
import com.guliguli.rpg.utilities.StatEffect;
import java.util.List;
import java.util.ArrayList;

public class Consumable extends Item {
    private int count;
    private ConsumableType consumableType;

    private List<StatEffect> effects;

    public Consumable(String name, Rarity rarity, int count, ConsumableType consumableType) {
        super(name, rarity);
        this.count = count;
        this.consumableType = consumableType;
        
        // Khởi tạo danh sách hiệu ứng rỗng
        this.effects = new ArrayList<>();
    }

    // THÊM: Method để thêm hiệu ứng vào vật phẩm này
    public void addEffect(StatEffect effect) {
        this.effects.add(effect);
    }

    // THÊM: Các getters cần thiết
    public int getCount() {
        return this.count;
    }

    public ConsumableType getConsumableType() {
        return this.consumableType;
    }

    public List<StatEffect> getEffects() {
        return this.effects;
    }

}