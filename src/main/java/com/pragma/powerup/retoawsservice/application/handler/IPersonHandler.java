package com.pragma.powerup.retoawsservice.application.handler;

import com.pragma.powerup.retoawsservice.application.dto.PersonRequest;
import com.pragma.powerup.retoawsservice.application.dto.PersonResponse;

public interface IPersonHandler {

    void savePerson(PersonRequest personRequest);

    PersonResponse getPerson(Long identificationNumber);
}
