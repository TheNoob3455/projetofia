package com.senai.fia.entity;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor

@Table
@Entity(name = "piloto")
public class Piloto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_Piloto;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "idade", nullable = true)
    private Integer idade;

    @Column(name = "numero", unique = true, nullable = false)
    private Integer numero;

    @Column(name = "carteira", nullable = false)
    private String  carteira;

    @Column(name = "pontuacao", nullable = true)
    private Double pontuacao;
}
