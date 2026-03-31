package beans;

import java.io.Serializable;
import java.beans.VetoableChangeListener;
import java.beans.PropertyVetoException;


public class Person implements Serializable {

    private String name;
    private int age;

    // Default constructor
    public Person() {}

    // Getter & Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}