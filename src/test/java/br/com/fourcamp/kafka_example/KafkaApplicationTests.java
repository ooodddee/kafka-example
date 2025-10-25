package br.com.fourcamp.kafka_example;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "app.bootstrap-messages=false")
class KafkaApplicationTests {

	@Test
	void contextLoads() {
	}

}
