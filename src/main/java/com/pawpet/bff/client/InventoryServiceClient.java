package com.pawpet.bff.client;

import com.pawpet.bff.dto.MedicationInfoDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

/**
 * Client para comunicarse con ms-invFarm (Microservicio de Inventario)
 * Puerto: 8080
 */
@Component
public class InventoryServiceClient {

    private final WebClient webClient;

    public InventoryServiceClient(WebClient.Builder webClientBuilder,
                                  @Value("${microservices.inventory.url}") String inventoryServiceUrl) {
        this.webClient = webClientBuilder
                .baseUrl(inventoryServiceUrl)
                .build();
    }

    /**
     * Obtiene todos los productos del inventario
     * GET /api/inventory/products
     */
    public Flux<Map> getAllProducts() {
        return webClient.get()
                .uri("/api/inventory/products")
                .retrieve()
                .bodyToFlux(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener productos del inventario: " + error.getMessage());
                    return Flux.empty();
                });
    }

    /**
     * Actualiza el stock de un producto
     * PATCH /api/inventory/products/{id}/stock?quantity={qty}&updateType={type}
     */
    public Mono<Map> updateProductStock(Long productId, Integer quantity, String updateType) {
        return webClient.patch()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/inventory/products/{id}/stock")
                        .queryParam("quantity", quantity)
                        .queryParam("updateType", updateType)
                        .build(productId))
                .retrieve()
                .bodyToMono(Map.class)
                .onErrorResume(error -> {
                    System.err.println("Error al actualizar stock del producto " + productId + ": " + error.getMessage());
                    return Mono.empty();
                });
    }

    /**
     * Obtiene información de un medicamento por SKU
     * GET /api/inventory/sku/{sku}
     */
    public Mono<MedicationInfoDTO> getMedicationBySku(String sku) {
        return webClient.get()
                .uri("/api/inventory/sku/{sku}", sku)
                .retrieve()
                .bodyToMono(MedicationInfoDTO.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener medicamento con SKU " + sku + ": " + error.getMessage());
                    return Mono.empty();
                });
    }

    /**
     * Obtiene información de múltiples medicamentos por sus SKUs
     * POST /api/inventory/batch
     */
    public Flux<MedicationInfoDTO> getMedicationsBySkus(List<String> skus) {
        return webClient.post()
                .uri("/api/inventory/batch")
                .bodyValue(skus)
                .retrieve()
                .bodyToFlux(MedicationInfoDTO.class)
                .onErrorResume(error -> {
                    System.err.println("Error al obtener medicamentos por SKUs: " + error.getMessage());
                    return Flux.empty();
                });
    }
}