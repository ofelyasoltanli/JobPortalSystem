package org.example.jobportalsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "org.example.jobportalsystem.entity")
@EnableJpaRepositories(basePackages = "org.example.jobportalsystem.repository")
public class JobPortalSystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(JobPortalSystemApplication.class, args);
	}
}
