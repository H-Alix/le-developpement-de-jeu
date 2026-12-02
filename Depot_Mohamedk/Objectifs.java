package Depot_Mohamedk;

import java.util.ArrayList;

/**
 * Objectif à capturer sur la carte hexagonale.
 * Sa zone est un rayon autour de lui, en coordonnées axiales (q, r) :
 * avec size = 1, c'est l'objectif lui-même plus ses 6 hexagones voisins.
 *
 * @author Mohamed
 * @version 1.1
 */
public class Objectifs { // TODO : ajouter "extends ..." quand la classe parente sera confirmée

    private final String name;
    private final int coordQ;
    private final int coordR;
    private final int size; // rayon de la zone
    private ObjectiveState objectiveState;

    public Objectifs(String name, int coordQ, int coordR, int size) {
        // TODO : appeler super(...) ici si la classe hérite d'une autre
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (size < 1) {
            throw new IllegalArgumentException("size doit être au moins 1");
        }
        this.name = name;
        this.coordQ = coordQ;
        this.coordR = coordR;
        this.size = size;
        this.objectiveState = ObjectiveState.NEUTRAL;
    }

    public String getName() { return name; }
    public int getCoordQ() { return coordQ; }
    public int getCoordR() { return coordR; }
    public int getSize() { return size; }

    public ObjectiveState getObjectiveState() { return objectiveState; }

    public void setObjectiveState(ObjectiveState objectiveState) {
        this.objectiveState = objectiveState;
    }

    /** Distance hexagonale (en nombre de cases) entre l'objectif et l'hexagone (q, r). */
    public int distanceTo(int q, int r) {
        int dq = q - coordQ;
        int dr = r - coordR;
        int ds = -dq - dr; // s = -q - r
        return (Math.abs(dq) + Math.abs(dr) + Math.abs(ds)) / 2;
    }

    /** Vrai si l'hexagone (q, r) est dans la zone de l'objectif. */
    public boolean isInZone(int q, int r) {
        return distanceTo(q, r) <= size;
    }

    /** Liste tous les hexagones de la zone, sous la forme {q, r}. */
    public ArrayList<int[]> getZone() {
        ArrayList<int[]> zone = new ArrayList<>();
        for (int dq = -size; dq <= size; dq++) {
            for (int dr = Math.max(-size, -dq - size); dr <= Math.min(size, -dq + size); dr++) {
                zone.add(new int[]{coordQ + dq, coordR + dr});
            }
        }
        return zone;
    }

    @Override
    public String toString() {
        return "Objectifs{name=" + name + ", q=" + coordQ + ", r=" + coordR
                + ", size=" + size + ", state=" + objectiveState + "}";
    }
}