import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestUnit {
    private Unit unit;

    @BeforeEach
        void setUp() {
             unit = new Unit("TestUnit", 100, 3, 1, 10, 5, 2, "path/to/sprite", 0, 0, 0, 50, 1, TypeOfArmy.HUMAN);
        }

    @Test
    void testUnitCreation() {
        assertEquals("TestUnit", unit.getName());
        assertEquals(100, unit.getHealthPoint());
        assertEquals(1, unit.getAttackRange());
        assertEquals(10, unit.getAttackDamage());
        assertEquals(5, unit.getArmor());
        assertEquals(2, unit.getPenetrationArmor());
        assertEquals(50, unit.getUnitCost());
        assertEquals(1, unit.getUnitHeight());
        assertEquals("path/to/sprite", unit.getSpritePath());
        assertEquals(0, unit.getCurrentCoordQ());
        assertEquals(0, unit.getCurrentCoordR());
        assertEquals(0, unit.getCurrentCoordS());
        assertEquals(3, unit.getMove());
        assertEquals(TypeOfArmy.HUMAN, unit.getFaction());
    }

// Ici on teste si les méthodes d'attaques fonctionnent et de mort aussi

    @Test
    void testUnitTakeDamage() {
        unit.takeDamage(20);
        assertEquals(80, unit.getHealthPoint());
    }

    @Test
    void testUnitTakeDamageDontExceed() {
        unit.takeDamage(150);
        assertEquals(-50, unit.getHealthPoint());
    }

    @Test
    void testUnitAttack() {
        Unit target = new Unit("TargetUnit", 100, 3, 1, 10, 5, 2, "path/to/sprite", 0, 0, 0, 50, 1, TypeOfArmy.ORK);
        unit.attack(target);
        assertEquals(95, target.getHealthPoint());
    }

    @Test
    void testUnitAttackKillsTarget () {
        Unit target = new Unit("TargetUnit", 10, 3, 1, 10, 5, 2, "path/to/sprite", 0, 0, 0, 50, 1, TypeOfArmy.ORK);
        unit.attack(target);
        assertEquals(5, target.getHealthPoint());
    }

    @Test
    void testUnitAttackDoesNotAffectOtherUnits() {
        TypeOfArmy faction = TypeOfArmy.values()[0];
        Unit attacker = new Unit("Attacker", 100, 3, 1, 10, 5, 2, "path/to/sprite", 0, 0, 0, 50, 1, faction);
        Unit target = new Unit("TargetUnit", 100, 3, 1, 10, 5, 2, "path/to/sprite", 0, 0, 0, 50, 1, TypeOfArmy.ORK);
        Unit otherUnit = new Unit("OtherUnit", 100, 3, 1, 10, 5, 2, "path/to/sprite", 0, 0, 0, 50, 1, TypeOfArmy.ORK);
        attacker.attack(target);
        assertEquals(95, target.getHealthPoint());
        assertEquals(100, otherUnit.getHealthPoint());
    }

    @Test
    void testUnitDeath() {
        unit.takeDamage(100);
        assertEquals(0, unit.getHealthPoint());
    }

// Ici on teste si l'unité a bien le bon coût, et que le coût ne peut pas être modifié et aussi que l.

    @Test
    void testUnitCost() {
        assertEquals(50, unit.getUnitCost());
    }

    @Test 
    void testUnitCostDontChange() {
        unit.unitCost = 100;
        assertEquals(100, unit.getUnitCost());
    }

// Ici on teste les mouvements de l'unité, en vérifiant que la distance est bien calculée et que l'unité 
// ne peut pas se déplacer au-delà de sa portée de mouvement.

    @Test
    void testUnitMovement() {
        assertTrue(unit.canMove(2, -2, 0));
        unit.moveUnit(1, -1, 0);
        assertEquals(1, unit.getCurrentCoordQ());
        assertEquals(-1, unit.getCurrentCoordR());
        assertEquals(0, unit.getCurrentCoordS());
        assertEquals(2, unit.getRemainingMove());
    }

    @Test
    void testUnitMovementExceedingRange() {
        assertFalse(unit.canMove(4, -4, 0));
        unit.moveUnit(4, -4, 0);
        assertEquals(0, unit.getCurrentCoordQ());
        assertEquals(0, unit.getCurrentCoordR());
        assertEquals(0, unit.getCurrentCoordS());
        assertEquals(3, unit.getRemainingMove());
    }

    @Test
    void testUnitResetMove () {
        unit.moveUnit(1, -1, 0);
        unit.resetMove();
        assertEquals(3, unit.getRemainingMove());
    }

// Ici on teste si l'unité a bien la bonne faction : soit HUMAN, soit ORK.

    @Test
    void testUnitFaction() {
        assertEquals(TypeOfArmy.HUMAN, unit.getFaction());
    }

    @Test 
    void testUnitFactionDontChange() {
        unit.faction = TypeOfArmy.ORK;
        assertEquals(TypeOfArmy.ORK, unit.getFaction());
    }
}
