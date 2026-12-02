package com.pragma.powerup.retoawsservice.application.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonResponse {

    private String uuid;
    private Long identificationNumber;
    private String name;
    private String email;
}
