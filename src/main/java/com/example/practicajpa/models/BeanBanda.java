package com.example.practicajpa.models;
import jakarta.persistence.*;

@Entity
@Table(name = "band")
public class BeanBanda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    
}
