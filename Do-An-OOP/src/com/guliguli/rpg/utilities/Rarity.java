package com.guliguli.rpg.utilities;

import java.awt.Color;

public enum Rarity {
    ONE_STAR("1 Sao", Color.GRAY, 1.0),
    TWO_STARS("2 Sao", Color.GREEN, 1.1),
    THREE_STARS("3 Sao", Color.BLUE, 1.25),
    FOUR_STARS("4 Sao", Color.MAGENTA, 1.5),
    FIVE_STARS("5 Sao", Color.ORANGE, 1.75);

    private final String displayName;
    private final Color color;
    private final double statModifier;

    Rarity(String displayName, Color color, double statModifier) {
        this.displayName = displayName;
        this.color = color;
        this.statModifier = statModifier;
    }

    public String getDisplayName () {
        return this.displayName;
    }

    public Color getColor () {
        return this.color;
    }

    public double getStatModifier () {
        return this.statModifier;
    }
}