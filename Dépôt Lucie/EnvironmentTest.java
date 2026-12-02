import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class EnvironmentTest {

    // Environment(typeOfTrap, numberOfTrap, damageOfTrap, spritePath, q, r, s, hexAssocie)
    // On passe null pour hexAssocie : ces tests n'en ont pas besoin.

    @Test
    public void testEnvironmentConstructorAndGetters() {
        Environment env = new Environment(TypeOfTrap.BOMB, 2, 10, "sprite.png", 1, -1, 0, null);

        assertEquals(TypeOfTrap.BOMB, env.getTypeOfTrap());
        assertEquals(2, env.getNumberOfTrap());
        assertEquals(10, env.getDamageOfTrap());
        assertEquals("sprite.png", env.getSpritePath());
        assertEquals(1, env.getTrapCoordq());
        assertEquals(-1, env.getTrapCoordr());
        assertEquals(0, env.getTrapCoords());
    }

    // Ici on teste si la méthode setTypeOfTrap fonctionne correctement
    @Test
    public void testSetTypeOfTrap() {
        Environment env = new Environment(TypeOfTrap.BOMB, 0, 0, "sprite.png", 0, 0, 0, null);
        env.setTypeOfTrap(TypeOfTrap.SPIKE);
        assertEquals(TypeOfTrap.SPIKE, env.getTypeOfTrap());
    }

    // Ici on teste si la méthode setNumberOfTrap limite correctement le nombre de pièges à 3
    @Test
    public void testSetNumberOfTrap() {
        Environment env = new Environment(TypeOfTrap.BOMB, 0, 0, "sprite.png", 0, 0, 0, null);
        env.setNumberOfTrap(5);
        assertEquals(3, env.getNumberOfTrap());
    }

    // Ici on teste si la méthode setNumberOfTrap fonctionne correctement pour des valeurs inférieures à 3
    @Test
    public void testSetNumberOfTrapWithinLimit() {
        Environment env = new Environment(TypeOfTrap.BOMB, 0, 0, "sprite.png", 0, 0, 0, null);
        env.setNumberOfTrap(2);
        assertEquals(2, env.getNumberOfTrap());
    }

    // Une bombe fait toujours 10 de dégâts, quelle que soit la valeur demandée (trop haute)
    @Test
    public void testSetDamageOfTrap() {
        Environment env = new Environment(TypeOfTrap.BOMB, 0, 0, "sprite.png", 0, 0, 0, null);
        env.setDamageOfTrap(15);
        assertEquals(10, env.getDamageOfTrap());
    }

    // Une bombe fait toujours 10 de dégâts, même si on demande moins
    @Test
    public void testSetDamageOfTrapForBomb() {
        Environment env = new Environment(TypeOfTrap.BOMB, 0, 0, "sprite.png", 0, 0, 0, null);
        env.setDamageOfTrap(5);
        assertEquals(10, env.getDamageOfTrap());
    }

    // Une pointe fait toujours 5 de dégâts
    @Test
    public void testSetDamageOfTrapForSpike() {
        Environment env = new Environment(TypeOfTrap.SPIKE, 0, 0, "sprite.png", 0, 0, 0, null);
        env.setDamageOfTrap(8);
        assertEquals(5, env.getDamageOfTrap());
    }

    @Test
    public void testSetSpritePath() {
        Environment env = new Environment(TypeOfTrap.BOMB, 0, 0, "sprite.png", 0, 0, 0, null);
        env.setSpritePath("newSprite.png");
        assertEquals("newSprite.png", env.getSpritePath());
    }

    // activateTrap ne modifie pas le nombre de pièges
    @Test
    public void testActivateTrapNoActivation() {
        Environment env = new Environment(TypeOfTrap.BOMB, 0, 0, "sprite.png", 0, 0, 0, null);
        env.activateTrap();
        assertEquals(0, env.getNumberOfTrap());
    }
}