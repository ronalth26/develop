package com.example.demo.controller;

import com.example.demo.exception.BadRequestException;
import com.example.demo.repository.Producto;
import com.example.demo.service.ProductoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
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

  /*  @GetMapping("/testv1/{nombre}")

    public List<Producto> getOneProducto(@PathVariable("nombre")Long nombre)
    {
        if (nombre>0){
            return productoService.getAllNombreProducto(nombre);
        }
        return null;
    }*/
    @GetMapping("/testv1/{nombre}/{edad}")

    public List<Producto> getOneProductov1(@PathVariable("nombre")String nombre, @PathVariable("id") double precio)
    {
        if (precio>0){
            return productoService.getAllProductoCustomv1(nombre, precio);
        }
        return null;
    }

    @PostMapping("/post2")
    public Producto create(@RequestBody Producto producto){
        return this.productoService.guardarProducto(producto);
    }

    // Crear un producto
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        log.info("crear producto: {}", producto);
        return productoService.guardarProducto(producto);
    }

  /*  @GetMapping("/testv1/{precio}/{nombre}")
    public ResponseEntity<String> getTestv1(@PathVariable Long id, @PathVariable double precio) {
        if (id == null || id == 0) {
            throw new BadRequestException("El id no puede ser vacio");
        }
        String result = this.productoService.getAllProductoCustomv1((id));

        return ResponseEntity.ok().body(result);
    }
*/
}