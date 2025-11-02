package com.example._2.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "users123")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
}
