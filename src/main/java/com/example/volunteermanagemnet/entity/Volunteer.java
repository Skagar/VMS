package com.example.volunteermanagemnet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "volunteers")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Volunteer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false, unique = true)
    private String phone;

    @Column(nullable = false)
    private Boolean availability;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private LocalDate registrationDate;

    @PrePersist
    protected void registration()
    {
        registrationDate=LocalDate.now();
    }

}
