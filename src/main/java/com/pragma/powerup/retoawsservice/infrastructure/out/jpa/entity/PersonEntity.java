package com.pragma.powerup.retoawsservice.infrastructure.out.jpa.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "person")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PersonEntity {

    @Id
    private String uuid;

    @Column(nullable = false, unique = true)
    private Long identificationNumber;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;
}
