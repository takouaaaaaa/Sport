package com.model;


/**
 * Base class representing a person in the club.
 */
public class Person {
    protected String firstName;
    protected String lastName;
    protected String email;
    protected String password;

    public Person(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return getFullName() + " (" + email + ")";
    }
}
