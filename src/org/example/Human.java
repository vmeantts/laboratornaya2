package org.example;

import java.util.Objects;

public class Human implements Comparable<Human> {

    private String firstName;
    private String lastName;
    private int age;

    public Human(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    // Сравнение по фамилии, имени и возрасту
    @Override
    public int compareTo(Human other) {

        int result = this.lastName.compareTo(other.lastName);

        if (result == 0) {
            result = this.firstName.compareTo(other.firstName);
        }

        if (result == 0) {
            result = Integer.compare(this.age, other.age);
        }

        return result;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Human)) {
            return false;
        }

        Human human = (Human) obj;

        return age == human.age
                && firstName.equals(human.firstName)
                && lastName.equals(human.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, age);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + ", " + age + " лет";
    }
}
