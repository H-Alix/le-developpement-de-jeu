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
        System.out.println("Création du Joueur 1 et du Joueur 2...");
        Joueur j1 = new Joueur(1, "Joueur 1");
        Joueur j2 = new Joueur(2, "Joueur 2");
        j1.selectArmee(TypeOfArmy.HUMAN);
        j2.selectArmee(TypeOfArmy.ORK);

        // 2. Composition des armées (budget / nombre d'unités)
        System.out.println("Composition des armées (Création d'armée)...");
        // CreationArmee creationArmee = new CreationArmee();
        // creationArmee.composerArmee(j1);
        // creationArmee.composerArmee(j2);

        


        // 3. Placement des troupes dans le World AVANT d'afficher la fenêtre
        monde.apparitionTroupes(j1, j2);

        // 4. Initialisation centralisée des tours et du score (sans doublon dans Main)
        GestionTours gestionTours = new GestionTours(j1, j2);
        GestionScore gestionScore = new GestionScore(j1, j2);
        gestionTours.demarrerPartie(); // Fait le tirage au sort automatiquement !
        gestionScore.afficherScores();

        // 5. Affichage de la fenêtre et détection des clics souris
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
                    System.out.println("q=" + HexClicked.q + " r=" + HexClicked.r + " s=" + HexClicked.s);
                }
            }
        });

         // Pause de 5 secondes (5000 millisecondes) avant le déplacement des unités test
        try {
            System.out.println("Attente de 5 secondes avant le déplacement des unités...");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
