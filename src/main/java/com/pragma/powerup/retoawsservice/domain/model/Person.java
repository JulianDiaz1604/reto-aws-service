package com.pragma.powerup.retoawsservice.domain.model;

public class Person {

    private Long identificationNumber;
    private String name;
    private String email;

    public Person() {
    }

    public Person(Long identificationNumber, String name, String email) {
        this.identificationNumber = identificationNumber;
        this.name = name;
        this.email = email;
    }

    public Long getIdentificationNumber() {
        return identificationNumber;
    }

    public void setIdentificationNumber(Long identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
