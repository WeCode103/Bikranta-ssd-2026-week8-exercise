package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Census class managing a list of {@link Person} instances.
 *
 * Task 1 (Issue #1): Complete addPerson, removePerson, countPeople, countMales, countFemales.
 * Task 2 (Issue #2): Complete sortOnAge, sortOnHeight, sortOnGender using Comparators.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Census {

    private final List<Person> people = new ArrayList<>();

    public void addPerson(Person person) {
        if (person != null) {
            people.add(person);
        }
    }

    public boolean removePerson(Person person) {
        return people.remove(person);
    }

    public List<Person> getPeople() {
        return Collections.unmodifiableList(people);
    }

    public int countPeople() {
        return people.size();
    }

    public int countMales() {
        int count = 0;
        for (Person person : people) {
            if (person.isMale()) {
                count++;
            }
        }
        return count;
    }

    public int countFemales() {
        return countPeople() - countMales();
    }

    public void sortOnAge() {
        // TODO (Issue #2): Sort 'people' in ascending order of age using Comparator / lambda
    }

    public void sortOnHeight() {
        // TODO (Issue #2): Sort 'people' in ascending order of height using Comparator / lambda
    }

    public void sortOnGender() {
        // TODO (Issue #2): Sort 'people' by gender using Boolean.compare(p1.isMale(), p2.isMale())
    }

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
