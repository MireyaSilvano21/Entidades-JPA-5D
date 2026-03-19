package com.example.practicajpa.models;
import jakarta.persistence.*;

@Entity
@Table(name = "song")
public class BeanCancion {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nombre;
    private String letra;
    private String banda;
    private boolean estado;

    
    @ManyToOne
    @JoinColumn(name="bandSong_id")
    private BeanBanda band;
}