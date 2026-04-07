package com.chat.app.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

	public  void registerStompEndpoints(StompEndpointRegistry registry) {

		registry.addEndpoint("/chat")
				.setAllowedOrigins("http://localhost:8080")
				.withSockJS();

	}

   public  void configureMessageBroker(MessageBrokerRegistry registry) {
		// set message broker("destination prefix")
		registry.enableSimpleBroker("/topic");
		
		// expect message with /app/sendmessage tells the server that if you get any sort of msgs with prefix process it
		registry.setApplicationDestinationPrefixes("/app");
	}

}
