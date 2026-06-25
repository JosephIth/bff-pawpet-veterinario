package com.pawpet.bff.websocket;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Mono;

/**
 * WebSocket Handler que retransmite eventos desde ms-control-and-tracer al frontend
 * TODO: Implementar conexión WebSocket con el microservicio de hospitalización
 */
@Component
public class HospitalizationWebSocketHandler implements WebSocketHandler {

    @Override
    public Mono<Void> handle(WebSocketSession session) {
        // Temporarily disabled - WebSocket proxy implementation needed
        return session.send(Mono.just(
                session.textMessage("{\"error\":\"WebSocket proxy not yet implemented\"}")
        )).then();
    }
}