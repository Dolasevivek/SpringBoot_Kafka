package com.vk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class ObjectRecieverApplication {

	public static void main(String[] args) {
		SpringApplication.run(ObjectRecieverApplication.class, args);
	}

}
