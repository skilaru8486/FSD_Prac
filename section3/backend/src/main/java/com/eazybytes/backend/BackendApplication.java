package com.eazybytes.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication(exclude = {ErrorMvcAutoConfiguration.class}) // Prevent the beans from being created
//@ComponentScan(basePackages = {"com.eazybytes.outerpack", "com.eazybytes.backend"})
@SpringBootApplication
public class BackendApplication {

	 static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

}
