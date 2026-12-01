package com.senai.fia.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.sql.Time;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Tempo de Volta")
@Entity
public class TempoDeVolta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(name = "minutos", nullable = false)
    private Integer minutos;

    @Column(name = "segundos", nullable = false)
    private Integer segundos;

    @Column(name = "milisegundos", nullable = false)
    private Integer milisegundos;

    @Column(name = "pista", nullable = false)
    private String pista;

    @ManyToOne
    @JoinColumn(name = "piloto", nullable = false)
    private Piloto piloto;

    @ManyToOne
    @JoinColumn(name = "carro", nullable = false)
    private Carros carro;
}