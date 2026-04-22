package org.blackhole;

public class AutoCraftersValues {
    static int energyMultyplayer = 520;
    static int base = 250;

    public static int energyAC(Tiers tiers){
        switch (tiers){
            case INFERIUM -> {return base + energyMultyplayer;}
            case PRUDENTIUM -> {return base + energyMultyplayer * 2;}
            case TERTIUM -> {return base + energyMultyplayer * 3;}
            case IMPERIUM -> {return base + energyMultyplayer * 4;}
            case SUPREMIUM -> {return base + energyMultyplayer * 5;}
            case AWAKENED -> {return base + energyMultyplayer * 6;}
            case INSANIUM -> {return base + energyMultyplayer * 7;}
            default -> throw new RuntimeException("Energy: Wrong tier");
        }
    }

    public static int speedAC(Tiers tiers){
        switch (tiers){
            case INFERIUM -> {return 150;}
            case PRUDENTIUM -> {return 90;}
            case TERTIUM -> {return 40;}
            case IMPERIUM -> {return 20;}
            case SUPREMIUM -> {return 10;}
            case AWAKENED -> {return 5;}
            case INSANIUM -> {return 1;}
            default -> throw new RuntimeException("Speed: Wrong tier");
        }
    }

    public enum Tiers{
        INFERIUM,
        PRUDENTIUM,
        TERTIUM,
        IMPERIUM,
        SUPREMIUM,
        INSANIUM,
        AWAKENED
    }
}
