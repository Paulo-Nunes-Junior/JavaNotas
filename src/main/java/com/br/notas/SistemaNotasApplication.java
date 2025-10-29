package com.br.notas;

// Importa classes do Spring Boot necessárias para iniciar a aplicação
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Define que esta classe é a aplicação Spring Boot principal
// @SpringBootApplication combina várias anotações:
// 1. @Configuration → permite definir beans e configurações
// 2. @EnableAutoConfiguration → ativa a configuração automática do Spring Boot
// 3. @ComponentScan → escaneia os pacotes para encontrar controllers, services, repositories etc.
@SpringBootApplication
public class SistemaNotasApplication {

    // Método main: ponto de entrada da aplicação Java
    public static void main(String[] args) {

        // Inicia a aplicação Spring Boot
        // Cria o contexto do Spring, inicializa o Tomcat e configura todos os beans
        SpringApplication.run(SistemaNotasApplication.class, args);
    }
}
