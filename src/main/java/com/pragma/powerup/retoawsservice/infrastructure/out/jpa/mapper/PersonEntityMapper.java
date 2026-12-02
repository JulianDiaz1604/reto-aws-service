package com.pragma.powerup.retoawsservice.infrastructure.out.jpa.mapper;

import com.pragma.powerup.retoawsservice.domain.model.Person;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.entity.PersonEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface PersonEntityMapper {

    PersonEntity toEntity(Person person);

    Person toPerson(PersonEntity personEntity);
}
