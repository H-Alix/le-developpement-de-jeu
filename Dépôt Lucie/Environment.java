/**
 * Represents traps in the game.
 * @author Lucie Huard
**/

public class Environment {
    private TypeOfTrap typeOfTrap;
    private int numberOfTrap;
    private int damageOfTrap;
    private String spritePath;
    private boolean isTrapActive = true;

    private int trapCoordq = 0;
    private int trapCoordr = 0;
    private int trapCoords = 0;
    private Hex hexAssocie;

    public Environment(TypeOfTrap typeOfTrap, int numberOfTrap, int damageOfTrap,
                       String spritePath, int trapCoordq, int trapCoordr,
                       int trapCoords, Hex hexAssocie) {
        this.typeOfTrap = typeOfTrap;
        this.numberOfTrap = numberOfTrap;
        this.damageOfTrap = damageOfTrap;
        this.spritePath = spritePath;
        this.hexAssocie = hexAssocie;
        this.trapCoordq = trapCoordq;
        this.trapCoordr = trapCoordr;
        this.trapCoords = trapCoords;
    }

    public int getTrapCoordq() {
        return trapCoordq;
    }

    public int getTrapCoordr() {
        return trapCoordr;
    }

    public int getTrapCoords() {
        return trapCoords;
    }

    public Hex getHexAssocie() {
        return hexAssocie;
    }

    public TypeOfTrap getTypeOfTrap() {
        return typeOfTrap;
    }

    public int getNumberOfTrap() {
        return numberOfTrap;
    }

    public int getDamageOfTrap() {
        return damageOfTrap;
    }

    public String getSpritePath() {
        return spritePath;
    }

    public void setTypeOfTrap(TypeOfTrap typeOfTrap) {
        this.typeOfTrap = typeOfTrap;
    }

    // Limite du nombre de pièges dans la map à 3
    public void setNumberOfTrap(int numberOfTrap) {
        if (numberOfTrap > 3) {
            this.numberOfTrap = 3;
        } else {
            this.numberOfTrap = numberOfTrap;
        }
    }

    // Limite les dégâts d'un piège à 10 HP
    public void setDamageOfTrap(int damageOfTrap) {
        if (typeOfTrap == TypeOfTrap.BOMB) {
            this.damageOfTrap = 10;
        } else if (typeOfTrap == TypeOfTrap.SPIKE) {
            this.damageOfTrap = 5;
        } else if (damageOfTrap < 0) {
            this.damageOfTrap = 0;
        } else if (damageOfTrap > 10) {
            this.damageOfTrap = 10;
        } else {
            this.damageOfTrap = damageOfTrap;
        }
    }

    public void setSpritePath(String spritePath) {
        this.spritePath = spritePath;
    }

    public void displayEnvironment() {
        System.out.println("Type of Trap: " + typeOfTrap);
        System.out.println("Number of Trap: " + numberOfTrap);
        System.out.println("Damage of Trap: " + damageOfTrap);
        System.out.println("Sprite Path: " + spritePath);
    }

    // Si le piège est une bombe, il explose dans un rayon de 2 cases.
    // Une pointe ne s'active que lorsqu'un ennemi marche dessus.
    public void activateTrap() {
        if (!isTrapActive) {
            System.out.println("The trap is inactive.");
            return;
        }

        if (typeOfTrap == TypeOfTrap.BOMB) {
            System.out.println("The trap explodes and deals " + damageOfTrap
                    + " damage to all enemies within a radius of 2 tiles.");
        } else if (typeOfTrap == TypeOfTrap.SPIKE) {
            System.out.println("The trap activates only when an enemy steps on it, dealing "
                    + damageOfTrap + " damage to the enemy.");
        } else {
            System.out.println("The trap is inactive.");
        }
    }

    public void deactivateTrap() {
        isTrapActive = false;
        System.out.println("The trap is deactivated.");
    }

    // Génère des coordonnées aléatoires pour faire apparaître le piège.
    public void spawnTrapRandomly() {
        int x = (int) (Math.random() * 10);
        int y = (int) (Math.random() * 10);
        System.out.println("The trap has spawned at coordinates (" + x + ", " + y + ").");
    }

    public void nospawnTrapInFaction() {
        System.out.println("The trap will not spawn in faction areas.");
    }

    public void noTrapInDecor() {
        System.out.println("The trap will not spawn in decor areas.");
    }

    public void deactivateTrapAfterActivation() {
        isTrapActive = false;
        System.out.println("The trap is deactivated after activation.");
    }

    public void colorTrapByType() {
        if (typeOfTrap == TypeOfTrap.BOMB) {
            System.out.println("The trap is colored yellow for BOMB type.");
        } else if (typeOfTrap == TypeOfTrap.SPIKE) {
            System.out.println("The trap is colored green for SPIKE type.");
        }
    }
}
