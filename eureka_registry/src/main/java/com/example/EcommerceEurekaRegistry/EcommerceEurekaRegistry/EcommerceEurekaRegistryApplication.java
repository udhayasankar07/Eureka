package com.example.EcommerceEurekaRegistry.EcommerceEurekaRegistry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EcommerceEurekaRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceEurekaRegistryApplication.class, args);
	}

}
