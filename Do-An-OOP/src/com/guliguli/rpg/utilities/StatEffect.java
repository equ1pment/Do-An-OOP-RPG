package com.guliguli.rpg.utilities;

public class StatEffect {
    public OperatorType operatorType;
    public double value;
    public Stat stat;

    public StatEffect (OperatorType operatorType, double value, Stat stat) {
        this.operatorType = operatorType;
        this.value = value;
        this.stat = stat;
    }
}