package com.guliguli.rpg.utilities;

import org.apache.commons.math3.random.MersenneTwister; // Library for Mersenne Twister algorithm

public class GameUtilities {
    
    private GameUtilities () {}

    public static final MersenneTwister RNG = new MersenneTwister(); // Create a Mersenne Twister generator name by "RNG"
}