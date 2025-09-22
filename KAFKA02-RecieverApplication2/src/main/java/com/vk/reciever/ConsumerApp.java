//publisher
package com.vk.reciever;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerApp {

	@Value("${tpc.name}")
	private String tpcName;

	@KafkaListener(topics = "${tpc.name}", groupId = "grp3")
	public void readMessage(String msg) {
		System.out.println("Recieved messages is ::" + msg);
	}

}
