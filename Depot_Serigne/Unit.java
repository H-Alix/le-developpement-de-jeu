
/**
 * Represents a unit in the game.
 * @author Lucie Huard
 */
public class Unit {

    protected String name;

    protected int healthPoint;
    protected int move;
    protected int moveRemaining; // Points de déplacement encore disponibles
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

    public TypeOfArmy faction;

    public Unit(String name, int healthPoint, int move, int attackRange, int attackDamage,
                int armor, int penetrationArmor, String spritePath, int currentCoordQ,
                int currentCoordR, int currentCoordS, int unitCost, int unitHeight,
                TypeOfArmy faction) {
        this.name = name;
        this.healthPoint = healthPoint;
        this.move = move;
        this.moveRemaining = move; // Au départ, tous les points sont disponibles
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
        this.faction = faction;
    }

    public String getName() {
        return this.name;
    }

    public int getHealthPoint() {
        return this.healthPoint;
    }

    public int getUnitCost() {
        return this.unitCost;
    }

    public int getUnitHeight() {
        return this.unitHeight;
    }

    public TypeOfArmy getFaction() {
        return this.faction;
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

    public int getMove() {
        return this.move;
    }

    // Retourne les points de déplacement encore disponibles
    public int getMoveRemaining() {
        return this.moveRemaining;
    }

    // Modifie les points de déplacement restants
    public void setMoveRemaining(int moveRemaining) {
        if (moveRemaining >= 0 && moveRemaining <= this.move) {
            this.moveRemaining = moveRemaining;
        }
    }

    // Réinitialise les points au début du tour de l'unité
    public void resetMoveRemaining() {
        this.moveRemaining = this.move;
    }

    public String getSpritePath() {
        return this.spritePath;
    }

    public void moveUnit(int newCoordQ, int newCoordR, int newCoordS) {
        this.currentCoordQ = newCoordQ;
        this.currentCoordR = newCoordR;
        this.currentCoordS = newCoordS;
    }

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

    public void setUnitCost(int cost) {
        this.unitCost = cost;
    }

    public void setUnitHeight(int height) {
        this.unitHeight = height;
    }

    public void setName(String name) {
        this.name = name;
    }
}
