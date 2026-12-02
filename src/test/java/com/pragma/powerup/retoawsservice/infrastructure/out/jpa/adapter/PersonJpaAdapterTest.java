package com.pragma.powerup.retoawsservice.infrastructure.out.jpa.adapter;

import com.pragma.powerup.retoawsservice.domain.model.Person;
import com.pragma.powerup.retoawsservice.infrastructure.exception.PersonAlreadyExistsException;
import com.pragma.powerup.retoawsservice.infrastructure.exception.PersonNotFoundException;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.entity.PersonEntity;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.mapper.PersonEntityMapper;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.repository.IPersonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonJpaAdapterTest {

    @Mock
    private IPersonRepository personRepository;
    @Mock
    private PersonEntityMapper personEntityMapper;

    @InjectMocks
    private PersonJpaAdapter personJpaAdapter;

    @Test
    void savePersonPersistsWhenIdentificationNumberDoesNotExist() {
        Person person = new Person(123L, "Julian Diaz", "julian@pragma.com.co");
        PersonEntity entity = new PersonEntity("11111111-1111-1111-1111-111111111111", 123L, "Julian Diaz", "julian@pragma.com.co");
        when(personRepository.findByIdentificationNumber(123L)).thenReturn(Optional.empty());
        when(personEntityMapper.toEntity(person)).thenReturn(entity);

        personJpaAdapter.savePerson(person);

        verify(personRepository).save(entity);
    }

    @Test
    void savePersonThrowsWhenIdentificationNumberAlreadyExists() {
        Person person = new Person(123L, "Julian Diaz", "julian@pragma.com.co");
        when(personRepository.findByIdentificationNumber(123L))
                .thenReturn(Optional.of(new PersonEntity("11111111-1111-1111-1111-111111111111", 123L, "Julian Diaz", "julian@pragma.com.co")));

        assertThrows(PersonAlreadyExistsException.class, () -> personJpaAdapter.savePerson(person));
        verify(personRepository, never()).save(org.mockito.ArgumentMatchers.any());
    }

    @Test
    void getPersonReturnsMappedPersonWhenFound() {
        PersonEntity entity = new PersonEntity("11111111-1111-1111-1111-111111111111", 123L, "Julian Diaz", "julian@pragma.com.co");
        Person person = new Person(123L, "Julian Diaz", "julian@pragma.com.co");
        when(personRepository.findByIdentificationNumber(123L)).thenReturn(Optional.of(entity));
        when(personEntityMapper.toPerson(entity)).thenReturn(person);

        Person result = personJpaAdapter.getPerson(123L);

        assertEquals(person, result);
    }

    @Test
    void getPersonThrowsWhenNotFound() {
        when(personRepository.findByIdentificationNumber(999L)).thenReturn(Optional.empty());

        assertThrows(PersonNotFoundException.class, () -> personJpaAdapter.getPerson(999L));
    }
}
