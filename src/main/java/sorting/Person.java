package sorting;

/**
 * Person class representing height, age, and gender.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Person {

    private int height;
    private int age;
    private boolean isMale;

    /**
     * Creates a person with a height, age, and gender.
     *
     * @param height the person's height in centimetres
     * @param age the person's age in years
     * @param isMale {@code true} for male, otherwise {@code false}
     * @throws IllegalArgumentException if height is not positive or age is negative
     */
    public Person(int height, int age, boolean isMale) {
        validateHeight(height);
        validateAge(age);
        this.height = height;
        this.age = age;
        this.isMale = isMale;
    }

    /**
     * Returns the person's height.
     *
     * @return height in centimetres
     */
    public int getHeight() {
        return height;
    }

    /**
     * Updates the person's height.
     *
     * @param height height in centimetres
     * @throws IllegalArgumentException if height is not positive
     */
    public void setHeight(int height) {
        validateHeight(height);
        this.height = height;
    }

    /**
     * Returns the person's age.
     *
     * @return age in years
     */
    public int getAge() {
        return age;
    }

    /**
     * Updates the person's age.
     *
     * @param age age in years
     * @throws IllegalArgumentException if age is negative
     */
    public void setAge(int age) {
        validateAge(age);
        this.age = age;
    }

    /**
     * Reports whether the person is male.
     *
     * @return {@code true} for male, otherwise {@code false}
     */
    public boolean isMale() {
        return isMale;
    }

    /**
     * Updates the person's gender.
     *
     * @param isMale {@code true} for male, otherwise {@code false}
     */
    public void setMale(boolean isMale) {
        this.isMale = isMale;
    }

    /**
     * Returns a human-readable representation of this person.
     *
     * @return the person's height, age, and gender
     */
    @Override
    public String toString() {
        return "Height: " + height + "cm, age: " + age + " years, " + (isMale ? "male" : "female");
    }

    private static void validateHeight(int height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than zero.");
        }
    }

    private static void validateAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
    }
}
