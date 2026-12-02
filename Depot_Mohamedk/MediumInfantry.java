/**
 * Infanterie moyenne : unité équilibrée.
 * Peut ignorer la couverture de la cible lors de son attaque moyenne.
 *
 * @author Mohamed
 * @version 1.0
 */
package Depot_Mohamedk;

public class MediumInfantry extends Infantry {

    protected boolean ignoreCouverture;

    public MediumInfantry(String name, int healthPoint, int move, int attackRange, int attackDamage,
                          int armor, int penetrationArmor, int spritePath, int currentCoordQ,
                          int currentCoordR, int currentCoordS, int unitCost, int unitHeight,
                          TypeOfArmy faction, int squadSize, boolean ignoreCouverture) {
        super(name, healthPoint, move, attackRange, attackDamage,
                armor, penetrationArmor, spritePath, currentCoordQ,
                currentCoordR, currentCoordS, unitCost, unitHeight,
                faction, squadSize);
        this.ignoreCouverture = ignoreCouverture;
    }

    public boolean isIgnoreCouverture() {
        return ignoreCouverture;
    }

    public void setIgnoreCouverture(boolean ignoreCouverture) {
        this.ignoreCouverture = ignoreCouverture;
    }

    /**
     * Attaque moyenne : dégâts normaux de l'escouade, réduits par l'armure de la cible.
     * Si ignoreCouverture est actif, l'armure de la cible est réduite de 1 supplémentaire.
     * Retourne les dégâts infligés (0 si hors de portée ou escouade détruite).
     */
    public int averageAttack(Unit target, int distance) {
        if (target == null) {
            throw new IllegalArgumentException("La cible ne peut pas être null");
        }
        if (isSquadDestroyed() || distance > attackRange) {
            return 0;
        }


        int effectiveArmor = target.getArmor() - penetrationArmor;
        if (ignoreCouverture) {
            effectiveArmor -= 1;
        }
        effectiveArmor = Math.max(0, effectiveArmor);

        int damage = Math.max(1, attackDamage * squadSize - effectiveArmor);
        target.takeDamage(damage);
        return damage;
    }

    @Override
    public String toString() {
        return super.toString() + "[ignoreCouverture=" + ignoreCouverture + "]";
    }
}