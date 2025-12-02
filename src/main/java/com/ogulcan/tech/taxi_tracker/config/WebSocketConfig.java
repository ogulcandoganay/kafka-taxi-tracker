package com.ogulcan.tech.taxi_tracker.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config){

        // frontend'in dinleyeceği topic prefixi
        config.enableSimpleBroker("/topic");

        // backend'e veri gonderirken kullanilacak prefix
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // WebSocket bağlantı noktası
        // setAllowedOriginPatterns("*") -> Her yerden (localhost vs) bağlantıya izin ver
        registry.addEndpoint("/ws-taxi").setAllowedOriginPatterns("*").withSockJS();
    }
}
