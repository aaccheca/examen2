package com.examen.productosservice.service;

import com.examen.productosservice.entity.Producto;
import com.examen.productosservice.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    @Transactional
    public void descontarStock(Long productoId, Integer cantidad) {
        Optional<Producto> optProducto = repository.findById(productoId);
        if (optProducto.isPresent()) {
            Producto producto = optProducto.get();
            if (producto.getStock() >= cantidad) {
                producto.setStock(producto.getStock() - cantidad);
                repository.save(producto);
                System.out.println("Stock descontado. Producto ID: " + productoId + ". Nuevo stock: " + producto.getStock());
            } else {
                System.err.println("Stock insuficiente para el Producto ID: " + productoId);
            }
        } else {
            System.err.println("Producto no encontrado con ID: " + productoId);
        }
    }
}
