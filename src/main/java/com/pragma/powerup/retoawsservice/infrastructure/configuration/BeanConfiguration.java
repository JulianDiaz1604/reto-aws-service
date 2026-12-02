package com.pragma.powerup.retoawsservice.infrastructure.configuration;

import com.pragma.powerup.retoawsservice.domain.api.IPersonServicePort;
import com.pragma.powerup.retoawsservice.domain.spi.IPersonPersistencePort;
import com.pragma.powerup.retoawsservice.domain.usecase.PersonUseCase;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.adapter.PersonJpaAdapter;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.mapper.PersonEntityMapper;
import com.pragma.powerup.retoawsservice.infrastructure.out.jpa.repository.IPersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final IPersonRepository personRepository;
    private final PersonEntityMapper personEntityMapper;

    @Bean
    public IPersonPersistencePort personPersistencePort() {
        return new PersonJpaAdapter(personRepository, personEntityMapper);
    }

    @Bean
    public IPersonServicePort personServicePort() {
        return new PersonUseCase(personPersistencePort());
    }
}
