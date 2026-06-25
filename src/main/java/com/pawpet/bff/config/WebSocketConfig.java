package com.pawpet.bff.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketTransportRegistration;
import org.springframework.web.socket.server.standard.ServerEndpointExporter;

/**
 * Configuración de WebSocket para comunicación en tiempo real
 * Habilita STOMP sobre WebSocket para actualizaciones de hospitalización
 */
@Configuration
@EnableWebSocket
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Configurar broker de mensajes
        // Los mensajes destinados a /topic se envían a todos los suscriptores
        config.enableSimpleBroker("/topic");
        
        // Los mensajes destinados a /app se enrutan a métodos @MessageMapping
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Registrar endpoint STOMP para conexiones WebSocket
        // Los clientes se conectarán a: ws://localhost:8084/ws/hospitalization
        registry.addEndpoint("/ws/hospitalization")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }

    @Override
    public void configureWebSocketTransport(WebSocketTransportRegistration registration) {
        // Configurar límites de transporte
        registration.setMessageSizeLimit(128 * 1024) // 128KB
                .setSendBufferSizeLimit(512 * 1024) // 512KB
                .setSendTimeLimit(20000) // 20 segundos
                .setTimeToFirstMessage(30000); // 30 segundos
    }

    /**
     * Bean para exponer endpoint WebSocket (alternativa a @ServerEndpoint)
     * Necesario para integración con Spring Messaging
     */
    @Bean
    public ServerEndpointExporter serverEndpointExporter() {
        return new ServerEndpointExporter();
    }
}