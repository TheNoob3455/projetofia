package com.senai.fia.service;


import com.senai.fia.entity.TempoDeVolta;
import com.senai.fia.repository.TempoDeVoltaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class TempoDeVoltaService {

    private final TempoDeVoltaRepository tempoDeVoltaRepository;

    public TempoDeVolta salvar(TempoDeVolta tempoDeVolta) {
        TempoDeVolta tempoDeVoltaSalvo = tempoDeVoltaRepository.save(tempoDeVolta);
        return tempoDeVoltaSalvo;
    }
}