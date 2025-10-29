package com.br.notas;

// Importa a anotação para definir testes com JUnit 5
import org.junit.jupiter.api.Test;

// Importa anotação do Spring Boot para testes de integração
import org.springframework.boot.test.context.SpringBootTest;

// Define que esta classe é um teste Spring Boot
// @SpringBootTest inicializa o contexto completo da aplicação para os testes
@SpringBootTest
class NotasApplicationTests {

	// Método de teste que verifica se o contexto do Spring Boot carrega
	// corretamente
	// Se houver problemas de configuração ou beans faltando, este teste falhará
	@Test
	void contextLoads() {
		// Não precisa de código, apenas verificar se o contexto inicia sem erros
	}
}
