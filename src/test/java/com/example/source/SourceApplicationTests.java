package com.example.source;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.cloud.stream.enabled=false"
})
class SourceApplicationTests {

	@Test
	void contextLoads() {
	}

}
