package com.example.cadastroautor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CadastroAutorApplication {

	public static void main(String[] args) {
		SpringApplication.run(CadastroAutorApplication.class, args);
	}

}

/*
http://localhost:8080/categorias/novo
http://localhost:8080/livros/novo
http://localhost:8080/autores/novo
http://localhost:8080/h2-console
http://localhost:8080/h2-console
SELECT * FROM LIVRO;
SELECT * FROM AUTOR;
SELECT * FROM CATEGORIA;
*/
