package com.profmcdan.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Table(name = "authors")
@Entity
@Data
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String biography;
    @ManyToOne
    private Publisher publisher;
}
