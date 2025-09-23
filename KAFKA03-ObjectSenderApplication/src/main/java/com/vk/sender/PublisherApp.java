//publisher
package com.vk.sender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.vk.model.Actor;

@Component
public class PublisherApp implements CommandLineRunner {

	@Autowired
	private KafkaTemplate<String, Actor> template;

	@Value("${tpc.name}")
	private String tpcName;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("PublisherApp.run()");
		// createing the object 
		
		Actor actor=new Actor(1001,"Mukesh","Hydrabad",80000.00);
		template.send(tpcName,"Actor Info",actor);
		
		System.out.println("Sender has sent the message");
		

	}

}
