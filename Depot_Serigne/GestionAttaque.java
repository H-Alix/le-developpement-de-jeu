
import java.util.List;

public class GestionAttaque {

    // ==============================
    // ATTRIBUTS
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
    // CALCUL DE LA DISTANCE
    // ==============================

    // Calcule la distance entre deux unités sur la grille hexagonale
    private int calculerDistance(Unit attacker, Unit target) {

        int distanceQ = Math.abs(
                attacker.getCurrentCoordQ() - target.getCurrentCoordQ());

        int distanceR = Math.abs(
                attacker.getCurrentCoordR() - target.getCurrentCoordR());

        int distanceS = Math.abs(
                attacker.getCurrentCoordS() - target.getCurrentCoordS());

        return Math.max(distanceQ, Math.max(distanceR, distanceS));
    }

    // ==============================
    // VERIFICATION DE LA PORTEE
    // ==============================

    public boolean isTargetInRange(Unit attacker) {

        if (target == null) {
            System.out.println("Aucune cible sélectionnée.");
            return false;
        }

        int distance = calculerDistance(attacker, target);

        if (distance <= attacker.attackRange) {
            return true;
        }

        System.out.println("Cible hors de portée.");
        return false;
    }

    // ==============================
    // VERIFICATION DE LA LIGNE DE VUE
    // ==============================

    // Arrondit les coordonnées d'un point sur la grille hexagonale
    private int[] arrondirCoordonnees(double q, double r, double s) {

        int rq = (int) Math.round(q);
        int rr = (int) Math.round(r);
        int rs = (int) Math.round(s);

        double diffQ = Math.abs(rq - q);
        double diffR = Math.abs(rr - r);
        double diffS = Math.abs(rs - s);

        if (diffQ > diffR && diffQ > diffS) {
            rq = -rr - rs;
        } else if (diffR > diffS) {
            rr = -rq - rs;
        } else {
            rs = -rq - rr;
        }

        return new int[]{rq, rr, rs};
    }

    // Vérifie si un décor se trouve entre l'attaquant et la cible
    public boolean isLineOfSightClear(Unit attacker, World world) {

        if (world == null || target == null) {
            return false;
        }

        // Une unité capable d'ignorer la couverture peut tirer à travers un décor
        if (attacker instanceof MediumInfantry
                && ((MediumInfantry) attacker).ignoreCouverture) {
            return true;
        }

        int distance = calculerDistance(attacker, target);

        // Vérification des cases intermédiaires
        for (int i = 1; i < distance; i++) {

            double t = (double) i / distance;

            double q = attacker.getCurrentCoordQ()
                    + (target.getCurrentCoordQ()
                    - attacker.getCurrentCoordQ()) * t;

            double r = attacker.getCurrentCoordR()
                    + (target.getCurrentCoordR()
                    - attacker.getCurrentCoordR()) * t;

            double s = attacker.getCurrentCoordS()
                    + (target.getCurrentCoordS()
                    - attacker.getCurrentCoordS()) * t;

            int[] coord = arrondirCoordonnees(q, r, s);

            for (Decor decor : world.getListDecor()) {

                if (decor.getQ() == coord[0]
                        && decor.getR() == coord[1]
                        && decor.getS() == coord[2]) {

                    System.out.println("Ligne de vue bloquée par un décor.");
                    return false;
                }
            }
        }

        return true;
    }

    // ==============================
    // CALCUL DE LA PROBABILITE DE TOUCHER
    // ==============================

    public double calculerProbabilite(int penetrationArmor, int targetArmor) {

        if (targetArmor <= 0) {
            return 0;
        }

        double ratio = (double) penetrationArmor / targetArmor;

        // Valeurs d'interpolation définies par l'équipe
        double[][] valeurs = {
                {0.5, 40},
                {0.75, 50},
                {1.0, 60},
                {1.5, 70},
                {2.0, 80}
        };

        // En dessous de 0,5 : on conserve la valeur de 40 %
        if (ratio <= 0.5) {
            return 40;
        }

        // Au-dessus de 2 : on conserve la valeur de 80 %
        if (ratio >= 2.0) {
            return 80;
        }

        // Interpolation linéaire entre les deux valeurs correspondantes
        for (int i = 0; i < valeurs.length - 1; i++) {

            double ratioMin = valeurs[i][0];
            double probaMin = valeurs[i][1];

            double ratioMax = valeurs[i + 1][0];
            double probaMax = valeurs[i + 1][1];

            if (ratio >= ratioMin && ratio <= ratioMax) {

                return probaMin
                        + (ratio - ratioMin)
                        * (probaMax - probaMin)
                        / (ratioMax - ratioMin);
            }
        }

        return 40;
    }

    // ==============================
    // VERIFICATION DE L'ATTAQUE RAPIDE
    // ==============================

    private boolean peutAttaqueRapide(Unit attacker) {

        // Seuls les véhicules légers peuvent utiliser cette capacité
        if (!(attacker instanceof VehiculesLegers)) {
            return false;
        }

        VehiculesLegers vehicule = (VehiculesLegers) attacker;

        // Vérifie si le véhicule possède la capacité
        if (!vehicule.isAttaqueRapideActive()) {
            return false;
        }

        // Vérifie la capacité initiale de déplacement
        if (vehicule.getMove() <= 0) {
            return false;
        }

        // Calcule le pourcentage de déplacement consommé
        int deplacementConsomme =
                vehicule.getMove() - vehicule.getMoveRemaining();

        double pourcentageConsomme =
                (double) deplacementConsomme / vehicule.getMove();

        // L'attaque rapide est possible à partir de 80 %
        return pourcentageConsomme >= 0.80;
    }

    // ==============================
    // NOMBRE DE TENTATIVES
    // ==============================

    private int getNombreTentatives(Unit attacker) {

        if (attacker instanceof Infantry) {
            return ((Infantry) attacker).getSquadSize();
        }

        return 1;
    }

    // ==============================
    // EXECUTION DE L'ATTAQUE
    // ==============================

    public void attaquer(Unit attacker, World world) {

        if (attacker == null || target == null) {
            System.out.println("Attaque impossible : attaquant ou cible absent.");
            return;
        }

        if (attacker.getHealthPoint() <= 0) {
            System.out.println("L'attaquant est éliminé.");
            return;
        }

        if (target.getHealthPoint() <= 0) {
            System.out.println("Cette unité est déjà éliminée.");
            return;
        }

        // 1. Vérification de la portée
        if (!isTargetInRange(attacker)) {
            return;
        }

        // 2. Vérification de la ligne de vue
        if (!isLineOfSightClear(attacker, world)) {
            return;
        }

        // 3. Détermine si l'attaque rapide est disponible
        boolean attaqueRapide = peutAttaqueRapide(attacker);

        // 4. Calcule la probabilité de toucher
        double probabilite = calculerProbabilite(
                attacker.penetrationArmor,
                target.armor
        );

        // 5. Détermine le nombre de tentatives
        int nombreTentatives = getNombreTentatives(attacker);

        int degatsTotaux = 0;
        int touches = 0;

        // 6. Chaque tentative possède son propre tirage aléatoire
        for (int i = 0; i < nombreTentatives; i++) {

            double tirage = Math.random() * 100;

            if (tirage < probabilite) {

                int degats = attacker.attackDamage;

                // Bonus de dégâts de l'attaque rapide
                if (attaqueRapide) {
                    degats = (int) Math.round(degats * 1.5);
                }

                degatsTotaux += degats;
                touches++;
            }
        }

        // 7. Application des dégâts cumulés
        if (degatsTotaux > 0) {
            damageTarget(degatsTotaux);
        } else {
            System.out.println("Toutes les tentatives ont échoué.");
        }

        System.out.println("Tentatives effectuées : " + nombreTentatives);
        System.out.println("Tentatives réussies : " + touches);

        if (attaqueRapide) {
            System.out.println("Attaque rapide activée : dégâts x1,5.");
        }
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

        System.out.println("Attaque effectuée !");
        System.out.println("Dégâts infligés : " + degats);
        System.out.println("Points de vie restants : "
                + Math.max(0, target.getHealthPoint()));

        if (target.getHealthPoint() <= 0) {
            System.out.println("L'unité a été éliminée !");
        }
    }

    // ==============================
    // GETTER
    // ==============================

    public Unit getTarget() {
        return target;
    }
}
