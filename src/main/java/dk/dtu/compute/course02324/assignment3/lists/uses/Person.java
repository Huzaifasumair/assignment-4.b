package dk.dtu.compute.course02324.assignment3.lists.uses;

import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class Person implements Comparable<Person> {

    final public String name;

    public double weight;

    private int age = 0;

    Person(@NotNull String name, @NotNull double weight, @NotNull int age) {
        if (name == null || weight <= 0 || age <= 0) {
            throw new IllegalArgumentException("Person must have a non-null name, weight > 0, and age > 0");
        }
        this.name = name;
        this.weight = weight;
        this.age = age;
    }

    @Override
    public int compareTo(@NotNull Person o) {// TODO this must be implemented properly according 3. b
        if (o == null) {
            throw new IllegalArgumentException("Argument of compareTo() must not be null");
        }
        int result = this.name.compareTo(o.name);
        if (result != 0) {
            return result;
        }
        result = Double.compare(this.weight, o.weight);
        if (result != 0) {
            return result;
        }

        return Integer.compare(this.age, o.age);
    }

    /**
     * Computes a simple string representation of this object.
     *
     * @return a string representation of this object
     */
    @Override
    public String toString() {
        // This could be automatically generated, but this automatically
        // generated representation is a bit too verbose. Therefore, we
        // chose a simpler representation here.
        return name + ", " + weight + "kg";
    }

    /*
     * The following two methods must be implemented in order to respect the contract of objects
     * with respect to equals(), hashCode() and compareTo() methods. The details and reasons
     * as to why will be discussed much later.
     *
     * The implementations can be done fully automatically my IntelliJ (using the two attributes
     * of person).
     *
     * @param o
     * @return
     */
    @Override
    public boolean equals(Object o) {

        // TODO this must be implemented in accordance with the compareTo() method!
        //      See lectures for course 02324!
        //      Also add JavaDocs for @param and @return !
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()){
            return false;
        }
        Person person = (Person) o;
        return Double.compare(weight, person.weight) == 0
                && age == person.age
                && Objects.equals(name, person.name);
    }


    @Override
    public int hashCode() {
        return Objects.hash(name, weight, age);


        // TODO this must be implemented note that hashcode needs to be consistent
        //      with equals (o1.equals(o1) implies o1.hashCode() == o2.hashCode())!
        //      See lectures for course 02324
        //      Also add JavaDocs should be added
    }

    public int getAge(){

        return age;
    }

    public void setAge(int age){
        if (age <= 0){
            throw new IllegalArgumentException("age must be greater then 0");
        } this.age = age;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight < 0){
            throw new IllegalArgumentException("weight must be greater then 0");
    }
        this.weight = weight;
    }
}
