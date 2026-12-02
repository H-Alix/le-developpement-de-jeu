package Depot_Mohamedk;

/**
 * États possibles d'un objectif sur la carte.
 * Un objectif est neutre au départ, puis capturé par l'un des deux joueurs.
 *
 * @author Mohamed
 * @version 1.0
 */
public enum ObjectiveState {

    /** Objectif non capturé. */
    NEUTRAL,

    /** Objectif capturé par le joueur 1. */
    CAPTURED_J1,

    /** Objectif capturé par le joueur 2. */
    CAPTURED_J2
}