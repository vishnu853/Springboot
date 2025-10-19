package com.dada;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServicesRegister01Application {

	public static void main(String[] args) {
		SpringApplication.run(ServicesRegister01Application.class, args);
	}

}
