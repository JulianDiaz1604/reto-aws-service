package com.pragma.powerup.retoawsservice.domain.api;

import com.pragma.powerup.retoawsservice.domain.model.Person;

public interface IPersonServicePort {

    void savePerson(Person person);

    Person getPerson(Long identificationNumber);
}
