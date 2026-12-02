import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.event.MouseInputAdapter;

/**
 * Classe principale du jeu TacticalWar.
 * Délègue désormais la gestion des tours à GestionTours et le score à GestionScore
 * afin d'éliminer tout doublon.
 *
 * @author Duane Marchais
 */
public class Main {

    private final String nameGame = "TacticalWar";

    /**
     * Exécute un tour de jeu en s'appuyant sur GestionTours et GestionScore.
     */
    public void deroulementTour(GestionTours gestionTours, GestionScore gestionScore) {
        Joueur joueurActuel = gestionTours.getJoueurActuel();
        System.out.println("\n================ MANCHE N° " + gestionTours.getNumeroManche() + " ================");
        System.out.println("-> Tour de " + joueurActuel.getNom() + " (" + joueurActuel.getArmee() + ") :");

        System.out.println("   [Phase Déplacement - " + joueurActuel.getNom() + "]");
        // Pour chaque unité de joueurActuel :
        // gestionDeplacement.nextPosChoice(q, r, s);
        // if (gestionDeplacement.mouvementPossible(...)) { unite.moveUnit(q, r, s); }

        System.out.println("   [Phase Attaque - " + joueurActuel.getNom() + "]");
        // Pour chaque unité vivante de joueurActuel :
        // gestionAttaque.attaquerCible(uniteAlliee, uniteEnnemie);

        // Passage au joueur suivant (et incrémentation de la manche si les 2 ont joué)
        gestionTours.passerTour();

        // Fin de manche : calcul des points d'objectifs (10 pts seul, 5 pts contesté, 0 sinon)
        // gestionScore.actualiserScore(pointsJ1, pointsJ2);
    }

        public static void main(String[] args) {
        Main game = new Main();
        World monde = new World(10, 20);

        // 1. Création des joueurs et choix des factions
        System.out.println("=== 1. CREATION DES JOUEURS ===");
        Joueur j1 = new Joueur(1, "Joueur 1");
        Joueur j2 = new Joueur(2, "Joueur 2");
        j1.selectArmee(TypeOfArmy.HUMAN);
        j2.selectArmee(TypeOfArmy.ORK);

        // 2. Création d'unités variées pour tester les classes filles (q + r + s = 0 !)
        System.out.println("\n=== 2. CREATION DES ARMEES & DECORS ===");
        LightInfantry scoutJ1 = new LightInfantry("Scout Humain", 80, 4, 3, 15, 5, 5, "", -8, 4, 4, 10, 1, TypeOfArmy.HUMAN, 4);
        MediumInfantry marineJ1 = new MediumInfantry("Space Marine", 100, 3, 4, 25, 10, 10, "", -6, 3, 3, 15, 1, TypeOfArmy.HUMAN, 4, true);
        VehiculesLegers buggyJ1 = new VehiculesLegers("Buggy Humain", 150, 5, 4, 30, 15, 12, "", -7, 5, 2, 25, 2, TypeOfArmy.HUMAN, 2);

        Infantry boyzJ2 = new Infantry("Ork Boyz", 110, 3, 2, 20, 6, 5, "", -3, 3, 0, 10, 1, TypeOfArmy.ORK, 4);
        VehiculesLegers trukJ2 = new VehiculesLegers("Truk Ork", 160, 5, 3, 35, 12, 10, "", 8, -4, -4, 25, 2, TypeOfArmy.ORK, 2);

        j1.addUnit(scoutJ1);
        j1.addUnit(marineJ1);
        j1.addUnit(buggyJ1);

        j2.addUnit(boyzJ2);
        j2.addUnit(trukJ2);

        // Placement de 10 décors aléatoires (après le fix du +1 dans Decor.java)
        for (int i = 0; i < 10; i++) {
            new Decor("", monde);
        }

        // Apparition des troupes sur la carte
        monde.apparitionTroupes(j1, j2);

        // 3. Test de GestionTours et GestionScore
        System.out.println("\n=== 3. DEMARRAGE PARTIE (TOURS & SCORE) ===");
        GestionTours gestionTours = new GestionTours(j1, j2);
        GestionScore gestionScore = new GestionScore(j1, j2);
        gestionTours.demarrerPartie();
        gestionScore.afficherScores();

        // 4. Affichage graphique et test du clic souris
        JFrame frame = new JFrame(game.nameGame + "_BETA");
        Affichage Affi = new Affichage(monde);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(Affi);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        Affi.addMouseListener(new MouseInputAdapter() {
            @Override
            public void mousePressed(MouseEvent mouse) {
                Hex HexClicked = Affi.getHexFromCoords(mouse.getX(), mouse.getY());
                if (HexClicked != null) {
                    System.out.println("Clic sur hexagone -> q=" + HexClicked.q + " r=" + HexClicked.r + " s=" + HexClicked.s);
                }
            }
        });

        // 5. Pause de 2 secondes pour voir les positions initiales, puis test visuel de déplacement
        try {
            System.out.println("\n=== 4. TEST DEPLACEMENT DANS 2 SECONDES ===");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Avant déplacement : " + marineJ1.getName() + " (RemainingMove = " + marineJ1.getRemainingMove() + ")");
        marineJ1.moveUnit(-5, 3, 2); // Avance de 1 case vers l'Ork Boyz (-3, 3, 0)
        trukJ2.moveUnit(6, -3, -3);  // Avance de 2 cases
        System.out.println("Après déplacement : " + marineJ1.getName() + " (RemainingMove = " + marineJ1.getRemainingMove() + ")");
        Affi.repaint();

        // 6. Test de GestionAttaque (à portée puis hors de portée)
        System.out.println("\n=== 5. TEST COMBAT (GESTION ATTAQUE) ===");
        GestionAttaque gestionAttaque = new GestionAttaque();
        System.out.println("Test 1 : Space Marine attaque Ork Boyz (distance = 2, portée = 4) :");
        gestionAttaque.attaquerCible(marineJ1, boyzJ2);

        System.out.println("\nTest 2 : Space Marine attaque Truk Ork (trop loin, hors portée) :");
        gestionAttaque.attaquerCible(marineJ1, trukJ2);

        // 7. Test fin de tour + resetMove + mise à jour du score
        System.out.println("\n=== 6. TEST PASSAGE DE TOUR & SCORE ===");
        gestionTours.passerTour();
        marineJ1.resetMove();
        System.out.println("RemainingMove après reset : " + marineJ1.getRemainingMove());
       
    }
}
