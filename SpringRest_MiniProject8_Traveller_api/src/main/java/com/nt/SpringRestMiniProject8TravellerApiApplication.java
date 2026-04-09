package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class SpringRestMiniProject8TravellerApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringRestMiniProject8TravellerApiApplication.class, args);
	}

}
