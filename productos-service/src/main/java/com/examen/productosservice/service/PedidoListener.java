package com.examen.productosservice.service;

import com.examen.productosservice.dto.PedidoEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoListener {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private ObjectMapper objectMapper;

    @KafkaListener(topics = "pedidos-topic", groupId = "productos-group")
    public void consumirPedido(String mensaje) {
        try {
            PedidoEvent evento = objectMapper.readValue(mensaje, PedidoEvent.class);
            System.out.println("Consumiendo evento de pedido para descontar stock: " + evento.getProductoId());
            productoService.descontarStock(evento.getProductoId(), evento.getCantidad());
        } catch (Exception e) {
            System.err.println("Error procesando mensaje de Kafka: " + e.getMessage());
        }
    }
}
