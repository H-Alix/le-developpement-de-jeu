/**
 * Infanterie légère : rapide et fragile.
 * Peut sprinter pour gagner 1 point de déplacement, une fois par tour.
 *
 * @author Mohamed
 * @version 1.0
 */
package Depot_Mohamedk;

public class LightInfantry extends Infantry {

    private static final int SPRINT_BONUS = 1;
    private boolean hasSprinted = false;

    public LightInfantry(String name, int healthPoint, int move, int attackRange, int attackDamage,
                         int armor, int penetrationArmor, int spritePath, int currentCoordQ,
                         int currentCoordR, int currentCoordS, int unitCost, int unitHeight,
                         TypeOfArmy faction, int squadSize) {
        super(name, healthPoint, move, attackRange, attackDamage,
                armor, penetrationArmor, spritePath, currentCoordQ,
                currentCoordR, currentCoordS, unitCost, unitHeight,
                faction, squadSize);
    }

    /** Sprint : +1 de déplacement, une seule fois par tour. Retourne false si déjà utilisé. */
    public boolean sprint() {
        if (hasSprinted) {
            return false;
        }
        this.move += SPRINT_BONUS;
        this.hasSprinted = true;
        return true;
    }

    /** À appeler à la fin du tour : retire le bonus de sprint et autorise un nouveau sprint. */
    public void endTurn() {
        if (hasSprinted) {
            this.move -= SPRINT_BONUS;
            this.hasSprinted = false;
        }
    }

    public boolean hasSprinted() {
        return hasSprinted;
    }

    @Override
    public String toString() {
        return super.toString() + "[move=" + move + ", sprinted=" + hasSprinted + "]";
    }
}