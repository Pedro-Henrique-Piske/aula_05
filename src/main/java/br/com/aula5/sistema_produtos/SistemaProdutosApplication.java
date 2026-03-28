package br.com.aula5.sistema_produtos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SistemaProdutosApplication {
    public static void main(String[] args) {
        SpringApplication.run(SistemaProdutosApplication.class, args);
    }
}