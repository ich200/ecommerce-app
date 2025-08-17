package com.enset.tp2.ecommerce_srv;

import com.enset.tp2.ecommerce_srv.entities.Product;
import com.enset.tp2.ecommerce_srv.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EcommerceSrvApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceSrvApplication.class, args);
	}

	@Bean
	CommandLineRunner init(ProductRepository repo) {
		return args -> {
			repo.save(new Product(null, "Laptop", 12000.0, 10));
			repo.save(new Product(null, "Mouse", 120.0, 60));
			repo.save(new Product(null, "Keyboard", 300.0, 30));
		};
	}
}




































