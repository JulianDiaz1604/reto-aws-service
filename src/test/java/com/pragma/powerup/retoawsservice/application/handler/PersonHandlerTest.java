package com.pragma.powerup.retoawsservice.application.handler;

import com.pragma.powerup.retoawsservice.application.dto.PersonRequest;
import com.pragma.powerup.retoawsservice.application.dto.PersonResponse;
import com.pragma.powerup.retoawsservice.application.mapper.PersonRequestMapper;
import com.pragma.powerup.retoawsservice.application.mapper.PersonResponseMapper;
import com.pragma.powerup.retoawsservice.domain.api.IPersonServicePort;
import com.pragma.powerup.retoawsservice.domain.model.Person;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonHandlerTest {

    @Mock
    private IPersonServicePort personServicePort;
    @Mock
    private PersonRequestMapper personRequestMapper;
    @Mock
    private PersonResponseMapper personResponseMapper;

    @InjectMocks
    private PersonHandler personHandler;

    @Test
    void savePersonMapsRequestAndDelegatesToServicePort() {
        PersonRequest request = new PersonRequest();
        request.setIdentificationNumber(123L);
        request.setName("Julian Diaz");
        request.setEmail("julian@pragma.com.co");
        Person person = new Person(123L, "Julian Diaz", "julian@pragma.com.co");
        when(personRequestMapper.toPerson(request)).thenReturn(person);

        personHandler.savePerson(request);

        verify(personRequestMapper).toPerson(request);
        verify(personServicePort).savePerson(person);
    }

    @Test
    void getPersonReturnsMappedResponse() {
        Person person = new Person(123L, "Julian Diaz", "julian@pragma.com.co");
        PersonResponse response = new PersonResponse();
        response.setIdentificationNumber(123L);
        response.setName("Julian Diaz");
        response.setEmail("julian@pragma.com.co");
        when(personServicePort.getPerson(123L)).thenReturn(person);
        when(personResponseMapper.toResponse(person)).thenReturn(response);

        PersonResponse result = personHandler.getPerson(123L);

        assertEquals(response, result);
        verify(personServicePort).getPerson(123L);
        verify(personResponseMapper).toResponse(person);
    }
}
