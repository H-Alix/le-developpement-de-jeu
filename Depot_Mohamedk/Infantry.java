/**
 * Classe mère des unités d'infanterie.
 * Gère la taille de l'escouade et les pertes de soldats,
 * communes à LightInfantry, MediumInfantry et HeavyInfantry.
 *
 * @author Mohamed
 * @version 1.0
 */
package Depot_Mohamedk;

public class Infantry extends Unit {

    protected int squadSize;
    protected final int maxSquadSize; // taille de départ, pour savoir combien de soldats restent

    public Infantry(String name, int healthPoint, int move, int attackRange, int attackDamage,
                    int armor, int penetrationArmor, int spritePath, int currentCoordQ,
                    int currentCoordR, int currentCoordS, int unitCost, int unitHeight,
                    TypeOfArmy faction, int squadSize) {
        super(name, healthPoint, move, attackRange, attackDamage,
                armor, penetrationArmor, spritePath, currentCoordQ,
                currentCoordR, currentCoordS, unitCost, unitHeight,
                faction);
        if (squadSize <= 0) {
            throw new IllegalArgumentException("squadSize doit être strictement positif");
        }
        this.squadSize = squadSize;
        this.maxSquadSize = squadSize;
    }

    public int getSquadSize() {
        return this.squadSize;
    }

    public int getMaxSquadSize() {
        return this.maxSquadSize;
    }

    public void setSquadSize(int squadSize) {
        this.squadSize = Math.max(0, Math.min(squadSize, maxSquadSize));
    }

    /** Retire des soldats de l'escouade (pertes au combat). */
    public void loseSoldiers(int losses) {
        setSquadSize(this.squadSize - Math.max(0, losses));
    }

    /** Une escouade vide est considérée comme détruite. */
    public boolean isSquadDestroyed() {
        return squadSize <= 0;
    }

    /** Ratio de soldats restants (1.0 = escouade complète), utile pour réduire les dégâts. */
    public double getSquadRatio() {
        return (double) squadSize / maxSquadSize;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name=" + name
                + ", hp=" + healthPoint
                + ", squad=" + squadSize + "/" + maxSquadSize + "}";
    }
}