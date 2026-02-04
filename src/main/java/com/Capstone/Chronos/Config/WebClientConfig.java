package com.Capstone.Chronos.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

	
	@Value("${jenkins.user}")
	private String jenkins_user;
	
	@Value("${jenkins.token}")
	private String jenkins_token;
	
	@Bean
	public WebClient webClient() {
		
		return WebClient.builder()
				.baseUrl("http://localhost:8080")
				.defaultHeaders(headers ->
                headers.setBasicAuth(jenkins_user, jenkins_token)
        )
				.build();
	}
}
