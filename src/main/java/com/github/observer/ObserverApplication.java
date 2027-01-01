package com.github.observer;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.function.serverless.web.ServerlessAutoConfiguration;

// ServerlessAutoConfiguration replaces Tomcat, so the app would start without opening a port.
// LambdaHandler does not need it: its container handler registers its own web server.
@SpringBootApplication(scanBasePackages = {"com.github.observer"}, exclude = ServerlessAutoConfiguration.class)
@OpenAPIDefinition
public class ObserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(ObserverApplication.class, args);
	}
}
