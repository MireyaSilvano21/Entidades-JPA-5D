package com.example.practicajpa.models;
import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class BeanUser {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nombre;
    private String apellidoP;
    private String apellidoM;
    private String numeroTelefono;
    private String correo;
    private String usuario;
    private String contraseña;
    private String instrumentos;

    @Enumerated(EnumType.STRING)
    private ENUM_ROLE role;

    @ManyToOne
    @JoinColumn(name="band_id")
    private BeanBanda band;

}