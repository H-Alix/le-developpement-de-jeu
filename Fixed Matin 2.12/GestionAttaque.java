public class GestionAttaque {

    // ==============================
    // ATTRIBUTS DE LA CLASSE
    // ==============================

    // Unité adverse sélectionnée comme cible
    private Unit target;

    // ==============================
    // CONSTRUCTEUR
    // ==============================

    public GestionAttaque() {
        target = null;
    }

    // ==============================
    // SELECTION DE LA CIBLE
    // ==============================

    public void selectTarget(Unit unite) {
        if (unite == null) {
            System.out.println("Aucune cible sélectionnée.");
            return;
        }
        target = unite;
        System.out.println("Cible sélectionnée : " + target.getName());
    }

    // ==============================
    // VERIFICATION DE LA PORTEE
    // ==============================

    public boolean isTargetInRange(Unit attaquant) {
        if (attaquant == null || target == null) {
            System.out.println("Attaquant ou cible manquant.");
            return false;
        }

        Hex hexAttaquant = new Hex(attaquant.getCurrentCoordQ(), attaquant.getCurrentCoordR(), attaquant.getCurrentCoordS());
        Hex hexCible = new Hex(target.getCurrentCoordQ(), target.getCurrentCoordR(), target.getCurrentCoordS());
        int distance = hexAttaquant.distance(hexCible);

        return isTargetInRange(distance, attaquant.getAttackRange());
    }

    public boolean isTargetInRange(int distance, int attackRange) {
        if (target == null) {
            System.out.println("Aucune cible sélectionnée.");
            return false;
        }
        if (distance <= attackRange) {
            return true;
        }
        System.out.println("Cible hors de portée (distance=" + distance + ", portée=" + attackRange + ").");
        return false;
    }

    // ==============================
    // VERIFICATION DE LA PENETRATION
    // ==============================

    public boolean isTargetArmorPierced(int penetrationArmor, int targetArmor) {
        return penetrationArmor >= targetArmor;
    }

    // ==============================
    // CALCUL DES DEGATS (SOURCE UNIQUE)
    // ==============================

    public int calculerDegats(int attackDamage, int penetrationArmor, int targetArmor) {
        // Si l'attaque pénètre l'armure, les dégâts sont complets
        if (isTargetArmorPierced(penetrationArmor, targetArmor)) {
            return attackDamage;
        }
        // Sinon, l'armure réduit les dégâts
        int degats = attackDamage - targetArmor;
        return Math.max(0, degats);
    }

    // ==============================
    // EXECUTION COMPLETE D'UNE ATTAQUE
    // ==============================

    /**
     * Méthode centralisée : vérifie la portée, calcule la pénétration d'armure
     * et inflige les dégâts si l'attaque est valide.
     */
    public boolean attaquerCible(Unit attaquant, Unit cible) {
        selectTarget(cible);
        if (!isTargetInRange(attaquant)) {
            return false;
        }
        int degats = calculerDegats(attaquant.getAttackDamage(), attaquant.getPenetrationArmor(), cible.getArmor());
        damageTarget(degats);
        return true;
    }

    // ==============================
    // APPLICATION DES DEGATS
    // ==============================

    public void damageTarget(int degats) {
        if (target == null) {
            System.out.println("Impossible d'attaquer : aucune cible.");
            return;
        }

        if (target.getHealthPoint() <= 0) {
            System.out.println("Cette unité est déjà éliminée.");
            return;
        }

        target.takeDamage(degats);

        System.out.println("Attaque effectuée sur " + target.getName() + " !");
        System.out.println("Dégâts infligés : " + degats);
        System.out.println("Points de vie restants : " + target.getHealthPoint());

        if (target.getHealthPoint() <= 0) {
            target.death();
            System.out.println("L'unité " + target.getName() + " a été éliminée !");
        }
    }

    // ==============================
    // GETTER
    // ==============================

    public Unit getTarget() {
        return target;
    }
}
