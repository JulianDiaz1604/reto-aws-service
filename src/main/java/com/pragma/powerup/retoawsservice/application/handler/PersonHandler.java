package com.pragma.powerup.retoawsservice.application.handler;

import com.pragma.powerup.retoawsservice.application.dto.PersonRequest;
import com.pragma.powerup.retoawsservice.application.dto.PersonResponse;
import com.pragma.powerup.retoawsservice.application.mapper.PersonRequestMapper;
import com.pragma.powerup.retoawsservice.application.mapper.PersonResponseMapper;
import com.pragma.powerup.retoawsservice.domain.api.IPersonServicePort;
import com.pragma.powerup.retoawsservice.domain.model.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PersonHandler implements IPersonHandler {

    private final IPersonServicePort personServicePort;
    private final PersonRequestMapper personRequestMapper;
    private final PersonResponseMapper personResponseMapper;

    @Override
    public void savePerson(PersonRequest personRequest) {
        personServicePort.savePerson(personRequestMapper.toPerson(personRequest));
    }

    @Override
    public PersonResponse getPerson(Long identificationNumber) {
        Person person = personServicePort.getPerson(identificationNumber);
        return personResponseMapper.toResponse(person);
    }
}
