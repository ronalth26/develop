package com.example.demo.controller;

import com.example.demo.repository.Producto;
import com.example.demo.service.ProductoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }
    Logger log = LoggerFactory.getLogger(ProductoService.class);

    // Obtener todos los productos
    @GetMapping
    public List<Producto> getAllProductos() {
        log.info("listar productos");
        return productoService.getAllProductos();
    }

    // Obtener un producto por ID
    @GetMapping("/{id}")
    public Producto getProductoById(@PathVariable Long id) {
        log.info("buscar producto con ID: {}", id);
        return productoService.getProductoById(id);
    }

    // Crear un producto
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        log.info("crear producto: {}", producto);
        return productoService.guardarProducto(producto);
    }

    // Actualizar un producto
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto producto) {
        log.info("actualizar producto con ID: {}", id);
        return productoService.actualizarProducto(id, producto);
    }

    // Eliminar un producto
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        log.info("eliminar producto con ID: {}", id);
        productoService.eliminarProducto(id);
        return "Producto eliminado correctamente con ID: " + id;
    }

    // GET - productos con precio mayor a {precio}
    @GetMapping("/precio-mayor/{precio}")
    public List<Producto> getProductosPrecioMayor(@PathVariable double precio) {
        log.info("Productos con precio mayor a: {}", precio);
        return productoService.getProductosPrecioMayor(precio);
    }

    // GET - productos cuyo nombre empieza
    @GetMapping("/nombre-letra")
    public List<Producto> getProductosNombreLetra(@RequestParam String letra) {
        log.info("productos cuyo nombre empieza con: {}", letra);
        return productoService.getProductosNombreLetra(letra);
    }



}