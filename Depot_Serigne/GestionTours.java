/**
 * Gestion des tours et des phases de jeu pour les deux joueurs.
 * <p>
 * Cette classe organise le déroulement de la partie en alternant
 * les tours des deux joueurs. Chaque joueur dispose de deux phases :
 * une phase de déplacement, suivie d'une phase d'attaque.
 * </p>
 *
 * <p>
 * Une nouvelle manche commence lorsque les deux joueurs ont terminé
 * leurs phases de déplacement et d'attaque.
 * </p>
 *
 * @author Serigne Mansour Diop
 * @version 1.0
 */
public class GestionTours {
import java.util.Random;

public class GestionTours {

    // Numéro de la manche actuelle
    private int numeroManche;

    // Les deux joueurs
    private Joueur joueur1;
    private Joueur joueur2;

    // Joueur qui joue actuellement
    private Joueur joueurActuel;

    // true = phase de déplacement
    // false = phase d'attaque
    private boolean phaseDeplacement;


    // ==============================
    // CONSTRUCTEUR
    // ==============================

    public GestionTours(Joueur joueur1, Joueur joueur2) {

        this.joueur1 = joueur1;
        this.joueur2 = joueur2;

        this.numeroManche = 1;
        this.joueurActuel = null;

        // Chaque joueur commence son tour par le déplacement
        this.phaseDeplacement = true;
    }


    // ==============================
    // TIRAGE AU SORT DU PREMIER JOUEUR
    // ==============================

    public void tirageOrdreTour() {

        Random random = new Random();

        int resultat = random.nextInt(2);

        if (resultat == 0) {
            joueurActuel = joueur1;
        } else {
            joueurActuel = joueur2;
        }

        System.out.println("Le premier joueur est : "
                + joueurActuel.getNom());
    }


    // ==============================
    // DÉMARRAGE DE LA PARTIE
    // ==============================

    public void demarrerPartie() {

        numeroManche = 1;

        tirageOrdreTour();

        // Le tour commence toujours par le déplacement
        phaseDeplacement = true;

        // Réinitialise les points de déplacement des unités
        reinitialiserDeplacement();

        System.out.println("Début de la partie !");
        System.out.println("Manche : " + numeroManche);
        System.out.println("Phase de déplacement : "
                + joueurActuel.getNom());
    }


    // ==============================
    // VÉRIFICATION DES PHASES
    // ==============================

    // Vérifie si le joueur peut déplacer ses unités
    public boolean peutDeplacer() {
        return joueurActuel != null && phaseDeplacement;
    }

    // Vérifie si le joueur peut attaquer
    public boolean peutAttaquer() {
        return joueurActuel != null && !phaseDeplacement;
    }


    // ==============================
    // FIN DE LA PHASE DE DÉPLACEMENT
    // ==============================

    public void terminerDeplacement() {

        if (joueurActuel == null) {
            System.out.println("La partie n'a pas encore commencé.");
            return;
        }

        if (!phaseDeplacement) {
            System.out.println("La phase de déplacement est déjà terminée.");
            return;
        }

        // On passe à la phase d'attaque
        phaseDeplacement = false;

        System.out.println("Déplacement terminé pour "
                + joueurActuel.getNom());

        System.out.println("Phase d'attaque : "
                + joueurActuel.getNom());
    }


    // ==============================
    // FIN DE LA PHASE D'ATTAQUE
    // ==============================

    public void terminerAttaque() {

        if (joueurActuel == null) {
            System.out.println("La partie n'a pas encore commencé.");
            return;
        }

        if (phaseDeplacement) {
            System.out.println("Vous devez terminer le déplacement avant d'attaquer.");
            return;
        }

        System.out.println("Attaques terminées pour "
                + joueurActuel.getNom());

        // On passe au joueur suivant
        passerAuJoueurSuivant();
    }


    // ==============================
    // PASSAGE AU JOUEUR SUIVANT
    // ==============================

    private void passerAuJoueurSuivant() {

        // Si le joueur actuel est le joueur 1
        if (joueurActuel == joueur1) {

            joueurActuel = joueur2;

        } else {

            // Sinon, le joueur 1 reprend la main
            joueurActuel = joueur1;

            // Une nouvelle manche commence
            numeroManche++;
        }

        // Le nouveau joueur commence par déplacer ses unités
        phaseDeplacement = true;

        // Réinitialisation des déplacements de ses unités
        reinitialiserDeplacement();

        System.out.println("------------------------------");
        System.out.println("Manche : " + numeroManche);
        System.out.println("C'est au tour de : "
                + joueurActuel.getNom());
        System.out.println("Phase de déplacement");
    }


    // ==============================
    // RÉINITIALISATION DES DÉPLACEMENTS
    // ==============================

    private void reinitialiserDeplacement() {

        for (Unit unite : joueurActuel.getListUnit()) {
            unite.resetMoveRemaining();
        }
    }


    // ==============================
    // GETTERS
    // ==============================

    public Joueur getJoueurActuel() {
        return joueurActuel;
    }

    public int getNumeroManche() {
        return numeroManche;
    }

    public boolean isPhaseDeplacement() {
        return phaseDeplacement;
    }
}
