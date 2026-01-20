package com.gfg.movieshark;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.gfg.movieshark", "controller", "service", "domain", "repository", "resource", "enums", "exception", "consumer", "config"})
@EnableJpaRepositories(basePackages = {"repository", "com.gfg.movieshark.repository"})
@EntityScan(basePackages = {"domain", "com.gfg.movieshark.domain"})
public class MoviesharkApplication {

	public static void main(String[] args) {
		SpringApplication.run(MoviesharkApplication.class, args);
	}

}
