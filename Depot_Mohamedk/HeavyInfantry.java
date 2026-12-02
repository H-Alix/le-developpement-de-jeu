/**
 * Infanterie lourde : lente, fortement blindée.
 * Possède un compteur de reset remis à zéro par l'attaque reset.
 *
 * @author Mohamed
 * @version 1.0
 */
package Depot_Mohamedk;

public class HeavyInfantry extends Infantry {

    protected int resetCounter;

    public HeavyInfantry(String name, int healthPoint, int move, int attackRange, int attackDamage,
                         int armor, int penetrationArmor, int spritePath, int currentCoordQ,
                         int currentCoordR, int currentCoordS, int unitCost, int unitHeight,
                         TypeOfArmy faction, int squadSize, int resetCounter) {
        super(name, healthPoint, move, attackRange, attackDamage,
                armor, penetrationArmor, spritePath, currentCoordQ,
                currentCoordR, currentCoordS, unitCost, unitHeight,
                faction, squadSize);
        if (resetCounter < 0) {
            throw new IllegalArgumentException("resetCounter ne peut pas être négatif");
        }
        this.resetCounter = resetCounter;
    }

    public int getResetCounter() {
        return resetCounter;
    }

    public void incrementResetCounter() {
        this.resetCounter++;
    }

    /** Attaque reset : remet le compteur à 0. */
    public void attaqueReset() {
        this.resetCounter = 0;
    }

    @Override
    public String toString() {
        return super.toString() + "[resetCounter=" + resetCounter + "]";
    }
}