package br.com.pedro.nossa_estante;

import br.com.pedro.nossa_estante.model.Estante;
import br.com.pedro.nossa_estante.repository.EstanteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NossaEstanteApplication {

	public static void main(String[] args) {
		SpringApplication.run(NossaEstanteApplication.class, args);
	}
	@Bean
	CommandLineRunner executar(EstanteRepository repository) {
		return args -> {
			repository.findAll().forEach(estante -> {
				System.out.println("ID: " + estante.getId());
				System.out.println("Nome: " + estante.getNome());
				System.out.println("Convite: " + estante.getCodigoConvite());
			});
		};
	}
}
