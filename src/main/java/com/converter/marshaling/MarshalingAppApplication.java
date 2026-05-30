package com.converter.marshaling;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class MarshalingAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MarshalingAppApplication.class, args);
	}

}
