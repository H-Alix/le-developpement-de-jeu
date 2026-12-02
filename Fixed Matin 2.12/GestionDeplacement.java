public class GestionDeplacement {
    private int selectedCoordQ;
    private int selectedCoordR;
    private int selectedCoordS;
    public GestionDeplacement() {
        selectedCoordQ = 0;
        selectedCoordR = 0;
        selectedCoordS = 0;
    }
    // enregistre les coordonnées de destination choisies
    public void nextPosChoice(int q, int r, int s) {
        selectedCoordQ = q;
        selectedCoordR = r;
        selectedCoordS = s;
    }
    //vérifie si l'unité peut avancer sur cette case (case par case + remainingMove)
    public boolean mouvementPossible(Unit unite, World world) {
        if (unite == null || world == null) {
            return false;
        }
        Hex destination = world.getHex(selectedCoordQ, selectedCoordR);
        if (destination == null) {
            return false;
        }
        if (unite.getRemainingMove() <= 0) {
            return false;
        }
        if (world.hasDecorAt(destination)) {
            return false;
        }
        if (world.getUnitAt(destination) != null) {
            return false;
        }
        // Déplacement case par case (distance == 1) 
        int distance = unite.distanceTo(selectedCoordQ, selectedCoordR, selectedCoordS);
        return distance == 1;
    }
    // applique réellement le déplacement (et diminue remainingMove)
    public void updatePos(Unit unite) {
        if (unite != null) {
            unite.moveUnit(selectedCoordQ, selectedCoordR, selectedCoordS);
            System.out.println(unite.getName() + " déplacé vers ("
                    + selectedCoordQ + ", " + selectedCoordR + ", " + selectedCoordS
                    + ") | RemainingMove = " + unite.getRemainingMove());
        }
    }
    public int getSelectedCoordQ() {
        return selectedCoordQ;
    }
    public int getSelectedCoordR() {
        return selectedCoordR;
    }
    public int getSelectedCoordS() {
        return selectedCoordS;
    }
}
