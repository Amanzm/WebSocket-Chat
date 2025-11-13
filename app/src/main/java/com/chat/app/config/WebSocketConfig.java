package com.chat.app.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    // defines method for configuring message handling with simple messaging protocols from WebSocket client
// STOMP(give structure to message) sits on websocket(for real time connection)

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/chat")
                .setAllowedOrigins("http://localhost:8080")
                .withSockJS(); // add Compatibility
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
// set  message broker
        registry.enableSimpleBroker("/topic"); // /topic/chatRoom1
        // expect message with /app/sendmessage

        registry.setApplicationDestinationPrefixes("/app");

}

// message broking : for routing messages...





}
