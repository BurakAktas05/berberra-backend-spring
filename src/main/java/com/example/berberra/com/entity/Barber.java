package com.example.berberra.com.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;

@Entity
@Table(name = "barbers")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Barber {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "first_name", nullable = false,length = 50)
    private String firstName;

    @Column(name = "last_name",nullable = false,length = 50)
    private String lastName;

    public Barber(String firstName, String lastName){
        this.firstName=firstName;
        this.lastName=lastName;
    }

}
