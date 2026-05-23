package com.examen.notificacionesservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificacionesListener {

    @KafkaListener(topics = "pedidos-topic", groupId = "notificaciones-group")
    public void consumirPedido(String mensaje) {
        System.out.println("Pedido recibido correctamente");
        System.out.println("Detalles del pedido: " + mensaje);
    }
}
