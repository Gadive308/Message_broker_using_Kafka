package org.example.prod_springboot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.kafka.bootstrap-servers=localhost:9092"
})
class ProdSpringbootApplicationTests {

	@Test
	void contextLoads() {
	}

}
