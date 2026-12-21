package sorting;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #1: Census Collection & Counting Tests")
public class Step1CensusCountingTest {

    @Test
    @DisplayName("addPerson, removePerson, and countPeople work accurately")
    void testAddRemoveAndCount() {
        Census c = new Census();
        Person p1 = new Person(170, 25, true);
        Person p2 = new Person(165, 22, false);

        c.addPerson(p1);
        c.addPerson(p2);
        c.addPerson(null);

        assertEquals(2, c.countPeople());
        assertTrue(c.removePerson(p1));
        assertFalse(c.removePerson(p1));
        assertEquals(1, c.countPeople());
    }

    @Test
    @DisplayName("countMales and countFemales return exact gender breakdowns")
    void testGenderCounts() {
        Census c = new Census();
        c.addPerson(new Person(175, 30, true));
        c.addPerson(new Person(180, 40, true));
        c.addPerson(new Person(160, 28, false));

        assertEquals(3, c.countPeople());
        assertEquals(2, c.countMales());
        assertEquals(1, c.countFemales());
    }

    @Test
    @DisplayName("Person rejects invalid constructor values")
    void testPersonValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Person(0, 20, true));
        assertThrows(IllegalArgumentException.class, () -> new Person(170, -1, true));
    }

    @Test
    @DisplayName("Person setters reject invalid values")
    void testPersonSetterValidation() {
        Person person = new Person(170, 20, true);

        assertThrows(IllegalArgumentException.class, () -> person.setHeight(-1));
        assertThrows(IllegalArgumentException.class, () -> person.setAge(-1));
    }
}
