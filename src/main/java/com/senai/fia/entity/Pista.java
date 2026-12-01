package com.senai.fia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor

@Table
@Entity(name = "pista")
public class Pista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_Pista;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "pais", nullable = false)
    private Integer pais;

    @Column(name = "metros", nullable = false)
    private Integer metros;

    @Column(name = "tipo", nullable = false)
    private String  tipo;
}
