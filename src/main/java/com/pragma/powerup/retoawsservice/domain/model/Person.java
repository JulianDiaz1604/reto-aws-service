package com.pragma.powerup.retoawsservice.domain.model;

public class Person {

    private String uuid;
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

    public Person(String uuid, Long identificationNumber, String name, String email) {
        this.uuid = uuid;
        this.identificationNumber = identificationNumber;
        this.name = name;
        this.email = email;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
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
