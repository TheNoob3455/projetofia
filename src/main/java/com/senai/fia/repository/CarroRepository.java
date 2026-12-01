package com.senai.fia.repository;


import com.senai.fia.entity.Carros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CarroRepository extends JpaRepository<Carros, Integer> {
}