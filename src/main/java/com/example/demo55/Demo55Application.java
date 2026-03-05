package com.example.demo55;

import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import Modelo.Clase;

@RestController
@SpringBootApplication
public class Demo55Application {

	public static void main(String[] args) {
		SpringApplication.run(Demo55Application.class, args);
	}

@GetMapping("/message")
public Clase messageview(){
	return new Clase(LocalDateTime.now(), "Hola Mundo");
}
}