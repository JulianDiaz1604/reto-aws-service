package com.pragma.powerup.retoawsservice.application.mapper;

import com.pragma.powerup.retoawsservice.application.dto.PersonRequest;
import com.pragma.powerup.retoawsservice.application.dto.PersonResponse;
import com.pragma.powerup.retoawsservice.domain.model.Person;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PersonMapperTest {

    private final PersonRequestMapper personRequestMapper = Mappers.getMapper(PersonRequestMapper.class);
    private final PersonResponseMapper personResponseMapper = Mappers.getMapper(PersonResponseMapper.class);

    @Test
    void toPersonMapsEveryField() {
        PersonRequest request = new PersonRequest();
        request.setIdentificationNumber(123L);
        request.setName("Julian Diaz");
        request.setEmail("julian@pragma.com.co");

        Person person = personRequestMapper.toPerson(request);

        assertEquals(123L, person.getIdentificationNumber());
        assertEquals("Julian Diaz", person.getName());
        assertEquals("julian@pragma.com.co", person.getEmail());
    }

    @Test
    void toResponseMapsEveryField() {
        Person person = new Person("11111111-1111-1111-1111-111111111111", 123L, "Julian Diaz", "julian@pragma.com.co");

        PersonResponse response = personResponseMapper.toResponse(person);

        assertEquals("11111111-1111-1111-1111-111111111111", response.getUuid());
        assertEquals(123L, response.getIdentificationNumber());
        assertEquals("Julian Diaz", response.getName());
        assertEquals("julian@pragma.com.co", response.getEmail());
    }
}
