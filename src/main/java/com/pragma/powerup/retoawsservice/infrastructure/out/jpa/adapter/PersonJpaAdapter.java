package com.pragma.powerup.retoawsservice.infrastructure.out.jpa.adapter;

import com.pragma.powerup.retoawsservice.domain.model.Person;
import com.pragma.powerup.retoawsservice.domain.spi.IPersonPersistencePort;
import com.pragma.powerup.retoawsservice.infrastructure.exception.PersonAlreadyExistsException;
import com.pragma.powerup.retoawsservice.infrastructure.exception.PersonNotFoundException;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.mapper.PersonEntityMapper;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.repository.IPersonRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PersonJpaAdapter implements IPersonPersistencePort {

    private final IPersonRepository personRepository;
    private final PersonEntityMapper personEntityMapper;

    @Override
    public void savePerson(Person person) {
        if (personRepository.findByIdentificationNumber(person.getIdentificationNumber()).isPresent()) {
            throw new PersonAlreadyExistsException();
        }
        personRepository.save(personEntityMapper.toEntity(person));
    }

    @Override
    public Person getPerson(Long identificationNumber) {
        return personEntityMapper.toPerson(personRepository.findByIdentificationNumber(identificationNumber)
                .orElseThrow(PersonNotFoundException::new));
    }
}
