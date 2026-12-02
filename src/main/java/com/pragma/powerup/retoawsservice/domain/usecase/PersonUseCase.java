package com.pragma.powerup.retoawsservice.domain.usecase;

import com.pragma.powerup.retoawsservice.domain.api.IPersonServicePort;
import com.pragma.powerup.retoawsservice.domain.model.Person;
import com.pragma.powerup.retoawsservice.domain.spi.IPersonPersistencePort;

public class PersonUseCase implements IPersonServicePort {

    private final IPersonPersistencePort personPersistencePort;

    public PersonUseCase(IPersonPersistencePort personPersistencePort) {
        this.personPersistencePort = personPersistencePort;
    }

    @Override
    public void savePerson(Person person) {
        personPersistencePort.savePerson(person);
    }

    @Override
    public Person getPerson(Long identificationNumber) {
        return personPersistencePort.getPerson(identificationNumber);
    }
}
