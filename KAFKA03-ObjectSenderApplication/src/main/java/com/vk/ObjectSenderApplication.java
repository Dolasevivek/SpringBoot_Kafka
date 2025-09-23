package com.vk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class ObjectSenderApplication {

	public static void main(String[] args) {
		SpringApplication.run(ObjectSenderApplication.class, args);
	}

}
