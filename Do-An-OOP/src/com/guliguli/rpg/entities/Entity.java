package com.guliguli.rpg.entities;

public abstract class Entity {
    // IDs
    private static long nextId = 0;
    protected long id;

    // Basic
    protected String name;
    protected int hp;

    // Level and XP
    protected int level;
    protected int xp;
    protected int xpToNextLevel;
    
    // Base stats (level 1)
    protected int baseMaxHP;
    protected int baseAttack;
    protected int baseDefense;

    // Real-time stats
    protected int maxHp;
    protected int attack;
    protected int defense;

    // Constructor
    public Entity (String name, int level, int baseMaxHP, int baseAttack, int baseDefense) {
        this.id = nextId++;
        this.name = name;
        this.level = level;
        this.xp = 0;
        this.baseMaxHP = baseMaxHP;
        this.baseAttack = baseAttack;
        this.baseDefense = baseDefense;

        calculateStats();

        this.hp = this.maxHp; // Full HP when spawns.
    }

    // Calculate stats scale from level
    private void calculateStats () {
        // Stats scale: Stat = base + (level - 1) * GrowthRate

        this.maxHp = this.baseMaxHP + (this.level - 1) * 2;
        this.attack = (int)(this.baseAttack + (this.level - 1) * 1.5);
        this.defense = (int)(this.baseDefense + (this.level - 1) * 1.1);

        this.xpToNextLevel = this.level * 100;
    }

    private void levelUp () {
        this.level++;
        this.xp = this.xp - this.xpToNextLevel;

        // Print a line when this *entity* levels up
        System.out.println(this.name + " đã lên cấp " + this.level + "!");

        // Re-calculate stats after level up
        calculateStats();

        // Heals 100% HP when levels up.
        this.hp = this.maxHp;

        System.out.println("HP: " + this.maxHp + " | Attack: " + this.attack + " | Defense: " + this.defense);
    }

    // Attack method
    public void attack(Entity target) {
        double reduction = target.damageReductionPercentage(this);

        int finalDamage = (int) (this.attack * (1.0 - reduction));

        if (finalDamage < 0) {
            finalDamage = 0;
        }

        System.out.println(this.name + " tấn công " + target.name);
        
        target.takeDamage(finalDamage);
    }

    public void takeDamage (int damage) {
        this.hp = this.hp - damage;
        // HP can't be negative. If negative, set it to zero.
        if (this.hp < 0) {
            this.hp = 0;
        }
        System.out.println(this.name + " còn lại " + this.hp + "/" + this.maxHp);
    }

    public void addXp (int amount) {
        // Dead entity can't gain XP
        if (!(isAlive())) {
            return;
        }
        
        this.xp = this.xp + amount;
        System.out.println(this.name + " nhận được " + amount + " XP.");

        // Level up multiple time
        while (this.xp >= this.xpToNextLevel) {
            levelUp();
        }
    }

    public boolean isAlive () {
        return this.hp > 0;
    }

    public long getId () {
        return id;
    }

    public String getName () {
        return this.name;
    }
    
    public int getHp () {
        return this.hp;
    }

    public int getDefense () {
        return this.defense;
    }

    public double damageReductionPercentage (Entity attacker) {
        // Percentage = Defense / Defense + 5 * Level (Attacker) + 500
        return (double) this.defense/(this.defense + 5 * attacker.level + 500);
    }
}