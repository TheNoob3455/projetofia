package com.senai.fia;

import com.senai.fia.entity.Piloto;
import com.senai.fia.repository.PilotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {

	@Autowired
	PilotoRepository pilotoRepository;

	public static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Piloto piloto = new Piloto();
		piloto.setNome("Kauan");
		piloto.setCarteira("FIA 2026");
		piloto.setNumero(1);
		piloto.setPontuacao(0.0);
		piloto.setIdade(21);

		pilotoRepository.save(piloto);

		List<Piloto> pilotos = pilotoRepository.findAll();

		for(Piloto p: pilotos){
			System.out.println(p);
		}
	}
}
