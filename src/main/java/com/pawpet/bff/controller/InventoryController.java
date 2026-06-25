package com.pawpet.bff.controller;

import com.pawpet.bff.client.InventoryServiceClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/inventory")
@Tag(name = "Inventario BFF", description = "API para gestión de inventario desde el portal veterinario")
public class InventoryController {

    private final InventoryServiceClient inventoryServiceClient;

    public InventoryController(InventoryServiceClient inventoryServiceClient) {
        this.inventoryServiceClient = inventoryServiceClient;
    }

    @GetMapping("/products")
    @Operation(summary = "Obtener todos los productos", description = "Retorna la lista completa de productos del inventario")
    public Flux<Map> getProducts() {
        return inventoryServiceClient.getAllProducts();
    }

    @PatchMapping("/products/{id}/stock")
    @Operation(summary = "Actualizar stock de un producto", description = "Actualiza la cantidad de stock de un producto")
    public Mono<ResponseEntity<Map>> updateStock(
            @PathVariable Long id,
            @RequestParam Integer quantity,
            @RequestParam(defaultValue = "MEDICAL_USE") String updateType) {
        return inventoryServiceClient.updateProductStock(id, quantity, updateType)
                .map(ResponseEntity::ok)
                .switchIfEmpty(Mono.just(ResponseEntity.notFound().build()));
    }
}