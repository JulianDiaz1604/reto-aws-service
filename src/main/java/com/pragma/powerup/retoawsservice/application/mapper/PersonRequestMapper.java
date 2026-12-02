package com.pragma.powerup.retoawsservice.application.mapper;

import com.pragma.powerup.retoawsservice.application.dto.PersonRequest;
import com.pragma.powerup.retoawsservice.domain.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface PersonRequestMapper {

    Person toPerson(PersonRequest personRequest);
}
