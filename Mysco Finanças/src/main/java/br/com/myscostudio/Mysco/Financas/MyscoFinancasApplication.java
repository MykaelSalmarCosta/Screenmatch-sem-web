package br.com.myscostudio.Mysco.Financas;

import br.com.myscostudio.Mysco.Financas.model.DadosSerie;
import br.com.myscostudio.Mysco.Financas.service.ConsumoApi;
import br.com.myscostudio.Mysco.Financas.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class MyscoFinancasApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(MyscoFinancasApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoApi = new ConsumoApi();
        var json = consumoApi.obterDados("https://www.omdbapi.com/?i=tt3896198&apikey=35252a11");
            System.out.println(json);
            ConverteDados conversor = new ConverteDados();
            DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        System.out.println(dados);
    }
}
