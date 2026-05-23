package com.examen.pedidosservice.controller;

import com.examen.pedidosservice.entity.Pedido;
import com.examen.pedidosservice.repository.PedidoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    private static final String TOPIC = "pedidos-topic";

    @GetMapping
    public List<Pedido> listarPedidos() {
        return repository.findAll();
    }

    @PostMapping
    public Pedido crearPedido(@RequestBody Pedido pedido) {
        Pedido savedPedido = repository.save(pedido);
        try {
            String mensaje = objectMapper.writeValueAsString(savedPedido);
            kafkaTemplate.send(TOPIC, mensaje);
            System.out.println("Pedido publicado en Kafka: " + mensaje);
        } catch (Exception e) {
            System.err.println("Error publicando en Kafka: " + e.getMessage());
        }
        return savedPedido;
    }
}
