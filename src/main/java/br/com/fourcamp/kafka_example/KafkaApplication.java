package br.com.fourcamp.kafka_example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class KafkaApplication {

	private static final Logger log = LoggerFactory.getLogger(KafkaApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(KafkaApplication.class, args);
	}

		@Bean
		@ConditionalOnProperty(value = "app.bootstrap-messages", havingValue = "true", matchIfMissing = true)
		CommandLineRunner commandLineRunner(KafkaTemplate<String, String> kafkaTemplate) {
		return args -> {
			for(int i = 0; i < 100; i++){
				try {
					kafkaTemplate.send("amigoscode", "hello kafka: " + i);
				} catch (Exception e) {
					// don't fail application startup when Kafka broker is not reachable
					log.warn("Failed to send bootstrap message to Kafka (continue startup): {}", e.toString());
				}
			}
		};
	}

}
