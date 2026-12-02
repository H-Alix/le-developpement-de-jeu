
/**
 * Véhicule léger, avec sa capacité d'attaque rapide.
 * Diop Serigne
 */
public class VehiculesLegers extends Vehicules {

    // Indique si le véhicule possède la capacité d'attaque rapide
    protected boolean attaqueRapideActive;

    public VehiculesLegers(String name, int healthPoint, int move, int attackRange,
                           int attackDamage, int armor, int penetrationArmor,
                           String spritePath, int currentCoordQ, int currentCoordR,
                           int currentCoordS, int unitCost, int unitHeight,
                           TypeOfArmy faction, int captureValeur) {

        super(name, healthPoint, move, attackRange, attackDamage, armor,
                penetrationArmor, spritePath, currentCoordQ, currentCoordR,
                currentCoordS, unitCost, unitHeight, faction, captureValeur);

        // 50 % de chances d'obtenir la capacité d'attaque rapide
        this.attaqueRapideActive = Math.random() < 0.5;
    }

    // Indique si le véhicule possède l'attaque rapide
    public boolean isAttaqueRapideActive() {
        return attaqueRapideActive;
    }

    // Méthode d'attaque rapide conservée
    public void attaqueRapide(Unit p_unit) {
        attack(p_unit);
    }
}
