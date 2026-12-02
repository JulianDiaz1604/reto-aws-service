package com.pragma.powerup.retoawsservice.domain.spi;

import com.pragma.powerup.retoawsservice.domain.model.Person;

public interface IPersonPersistencePort {

    void savePerson(Person person);

    Person getPerson(Long identificationNumber);
}
