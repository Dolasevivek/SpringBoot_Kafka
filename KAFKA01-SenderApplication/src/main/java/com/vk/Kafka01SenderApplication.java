package com.vk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class Kafka01SenderApplication {

	public static void main(String[] args) {
		SpringApplication.run(Kafka01SenderApplication.class, args);
	}

}
