/**
 * Represents a unit in the game.
 * @author Lucie Huard
**/

public class Unit {

    protected String name;

    protected int healthPoint;
    protected int attackRange;
    protected int attackDamage;
    protected int armor;
    protected int penetrationArmor;

    protected String spritePath;
    protected int currentCoordQ;
    protected int currentCoordR;
    protected int currentCoordS;

    protected int unitCost;
    protected int unitHeight;

    protected int move;
    protected final int defaultMove;
    protected int remainingMove;

    public TypeOfArmy faction;

    public Unit(String name, int healthPoint, int move, int attackRange, int attackDamage, int armor, int penetrationArmor, 
                String spritePath, int currentCoordQ, int currentCoordR, int currentCoordS, int unitCost, int unitHeight, TypeOfArmy faction) {
        this.name = name;

        this.healthPoint = healthPoint;
        this.attackRange = attackRange;
        this.attackDamage = attackDamage;
        this.armor = armor;
        this.penetrationArmor = penetrationArmor;

        this.spritePath = spritePath;
        this.currentCoordQ = currentCoordQ;
        this.currentCoordR = currentCoordR;
        this.currentCoordS = currentCoordS;

        this.unitCost = unitCost;
        this.unitHeight = unitHeight;

        this.move = move;
        this.defaultMove = move;
        this.remainingMove = move;

        this.faction = faction;
    }

    // Méthodes type getters

    public String getName() {
        return this.name;
    }

    public int getHealthPoint() {
        return this.healthPoint;
    }

    public int getAttackRange() {
        return this.attackRange;
    }

    public int getAttackDamage() {
        return this.attackDamage;
    }

    public int getArmor() {
        return this.armor;
    }

    public int getPenetrationArmor() {
        return this.penetrationArmor;
    }

    public String getSpritePath() {
        return this.spritePath;
    }

    public int getCurrentCoordQ() {
        return this.currentCoordQ;
    }

    public int getCurrentCoordR() {
        return this.currentCoordR;
    }

    public int getCurrentCoordS() {
        return this.currentCoordS;
    }

    public int getUnitCost() {
        return this.unitCost;
    }

    public int getUnitHeight() {
        return this.unitHeight;
    }

    public int getMove() {
        return this.move;
    }

    public int getRemainingMove() {
        return this.remainingMove;
    }

    public TypeOfArmy getFaction() {
        return this.faction;
    }

    // Méthodes type setters

    public void setName(String name) {
        this.name = name;
    }
    
    public void setUnitCost(int cost) {
        this.unitCost = cost;
    }

    public void setUnitHeight(int height) {
        this.unitHeight = height;
    } 

    // Méthodes (setters) de déplacement

    public int distanceTo(int q, int r, int s) {
        return (Math.abs(q - this.currentCoordQ)
                + Math.abs(r - this.currentCoordR)
                + Math.abs(s - this.currentCoordS)) / 2;
    }

    // Ici on divise par 2 car on veut la distance hexagonale, donc les coordonnées sont divisées par 2.
    
    public int distanceTo(Unit other) {
        return distanceTo(other.currentCoordQ, other.currentCoordR, other.currentCoordS);
    }

    // Ici on ne divise pas par 2 car on veut la distance en nombre de cases, pas en distance hexagonale donc les coordonnées ne sont pas divisées.
    
    public boolean canMove(int newCoordQ, int newCoordR, int newCoordS) {
        int distance = distanceTo(newCoordQ, newCoordR, newCoordS);
        return distance <= this.remainingMove;
    }

    // Ici on fait un boolean pour savoir si l'unité peut se déplacer à la case voulue, en comparant la distance avec 
    // le nombre de points de mouvement restant.

    public void moveUnit(int newCoordQ, int newCoordR, int newCoordS) {
        if (!canMove(newCoordQ, newCoordR, newCoordS)) {
            return;
        }
        this.remainingMove -= distanceTo(newCoordQ, newCoordR, newCoordS); // distance calculée avant les coordonnées :)
        this.currentCoordQ = newCoordQ;
        this.currentCoordR = newCoordR;
        this.currentCoordS = newCoordS;
    }

    public void resetMove() {
        this.remainingMove = this.move;
    }

    // Méthodes de combat

    public void takeDamage(int damage) {
        this.healthPoint -= damage;
    }

    public void death() {
        this.healthPoint = 0;
    }

    public void attack(Unit target) {
        int damage = this.attackDamage - target.armor;
        if (damage < 0) {
            damage = 0;
        }
        target.takeDamage(damage);
    }
}
