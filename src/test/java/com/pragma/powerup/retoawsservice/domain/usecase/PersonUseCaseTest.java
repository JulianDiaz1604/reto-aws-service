package com.pragma.powerup.retoawsservice.domain.usecase;

import com.pragma.powerup.retoawsservice.domain.model.Person;
import com.pragma.powerup.retoawsservice.domain.spi.IPersonPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PersonUseCaseTest {

    private IPersonPersistencePort personPersistencePort;
    private PersonUseCase personUseCase;

    @BeforeEach
    void setUp() {
        personPersistencePort = mock(IPersonPersistencePort.class);
        personUseCase = new PersonUseCase(personPersistencePort);
    }

    @Test
    void savePersonDelegatesToPersistencePort() {
        Person person = new Person(123L, "Julian Diaz", "julian@pragma.com.co");

        personUseCase.savePerson(person);

        ArgumentCaptor<Person> captor = ArgumentCaptor.forClass(Person.class);
        verify(personPersistencePort).savePerson(captor.capture());
        assertNotNull(captor.getValue().getUuid());
        assertEquals(123L, captor.getValue().getIdentificationNumber());
        assertEquals("Julian Diaz", captor.getValue().getName());
        assertEquals("julian@pragma.com.co", captor.getValue().getEmail());
    }

    @Test
    void savePersonGeneratesAUniqueUuidForEachPerson() {
        Person first = new Person(123L, "Julian Diaz", "julian@pragma.com.co");
        Person second = new Person(456L, "Ana Perez", "ana@pragma.com.co");

        personUseCase.savePerson(first);
        personUseCase.savePerson(second);

        assertNotNull(first.getUuid());
        assertNotNull(second.getUuid());
        org.junit.jupiter.api.Assertions.assertNotEquals(first.getUuid(), second.getUuid());
    }

    @Test
    void getPersonReturnsPersonFromPersistencePort() {
        Person expected = new Person(123L, "Julian Diaz", "julian@pragma.com.co");
        when(personPersistencePort.getPerson(123L)).thenReturn(expected);

        Person result = personUseCase.getPerson(123L);

        assertEquals(expected, result);
        verify(personPersistencePort).getPerson(123L);
    }
}
