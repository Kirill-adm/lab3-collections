import java.util.Objects;

public class Human implements Comparable<Human> {
    private final String name;
    private final String lastName;
    private final int age;

    public Human(String name, String lastName, int age) {
        this.name = name;
        this.lastName = lastName;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    @Override
    public int compareTo(Human other) {
        return lastName.compareTo(other.lastName);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;

        if (object == null || getClass() != object.getClass())
            return false;

        Human other = (Human) object;

        return age == other.age && name.equals(other.name) && lastName.equals(other.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, lastName, age);
    }

    @Override
    public String toString() {
        return name + " " + lastName + ", " + age;
    }
}
