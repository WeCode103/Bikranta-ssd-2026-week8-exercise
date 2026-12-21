package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Census class managing a list of {@link Person} instances.
 * Task 1 (Issue #1): Complete addPerson, removePerson, countPeople, countMales, countFemales.
 * Task 2 (Issue #2): Complete sortOnAge, sortOnHeight, sortOnGender using Comparators.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Census {

    private final List<Person> people = new ArrayList<>();

    /**
     * Adds a non-null person to the census.
     *
     * @param person person to add; {@code null} values are ignored
     */
    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    /**
     * Removes the first matching person from the census.
     *
     * @param person person to remove
     * @return {@code true} if a person was removed
     */
    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    /**
     * Returns an unmodifiable view of the people in the census.
     *
     * @return unmodifiable list of census members
     */
    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    /**
     * Counts every person in the census.
     *
     * @return the number of census members
     */
    public int countPeople() {
        return people.size();
    }

    /**
     * Counts census members identified as male.
     *
     * @return the number of male census members
     */
    public int countMales() {
        int count = 0;
        for (Person person : people) {
            if (person.isMale()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts census members identified as female.
     *
     * @return the number of female census members
     */
    public int countFemales() {
        return countPeople() - countMales();
    }

    /**
     * Sorts census members in ascending age order.
     */
    public void sortOnAge() {
        people.sort(Comparator.comparingInt(Person::getAge));
    }

    /**
     * Sorts census members in ascending height order.
     */
    public void sortOnHeight() {
        people.sort(Comparator.comparingInt(Person::getHeight));
    }

    /**
     * Sorts census members by gender, placing females before males.
     */
    public void sortOnGender() {
        people.sort((p1, p2) -> Boolean.compare(p1.isMale(), p2.isMale()));
    }

    /**
     * Returns a human-readable representation of the census.
     *
     * @return the census header, members, and footer
     */
    @Override
    public String toString() {
        StringBuilder buffer = new StringBuilder();
        buffer.append("People in census\n----------------\n");
        for (Person person : people) {
            buffer.append(person).append("\n");
        }
        buffer.append("----------------\n");
        return buffer.toString();
    }
}
