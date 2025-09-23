//publisher
package com.vk.reciever;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.vk.model.Actor;

@Component
public class ConsumerApp {

	@Value("${tpc.name}")
	private String tpcName;

	@KafkaListener(topics = "${tpc.name}", groupId = "grp1")
	public void readMessage(Actor actor) {
		System.out.println("Recieved messages is ::" + actor);
	}

}
