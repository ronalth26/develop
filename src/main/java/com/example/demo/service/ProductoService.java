package com.example.demo.service;

import com.example.demo.repository.Producto;
import com.example.demo.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // Obtener todos los productos
    public List<Producto> getAllProductos() {
        Producto oneProducto = new Producto();//
        return productoRepository.findAll();
    }

    // Guardar un producto
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    // Buscar un producto por ID
    public Producto getProductoById(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    // Actualizar un producto
    public Producto actualizarProducto(Long id, Producto productoDetalles) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));

        producto.setNombre(productoDetalles.getNombre());
        producto.setPrecio(productoDetalles.getPrecio());


        return productoRepository.save(producto);
    }

    // Eliminar un producto
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no existe con ID: " + id);
        }
        productoRepository.deleteById(id);
    }


    // Obtener productos con precio mayor a cierto valor
    public List<Producto> getProductosPrecioMayor(double precio) {
        return productoRepository.findByPrecioGreaterThan(precio);
    }

    // Obtener productos cuyo nombre empieza con cierta letra
    public List<Producto> getProductosNombreLetra(String letra) {
        return productoRepository.findByNombreStartingWithIgnoreCase(letra);


    }

    /*este es de pacientes que tiene que estar en reto 1
    public void deleteOnePatient(Long id{
    this.patientRepository.buscarPorNombre(nombre);
    log.info("Total lista()",lstPatents.stream().count())

    return lstPatents
    }
     */
/*
    public void eliminarProducto(Long id) {
        List<Producto> lstProduct = new ArrayList<Producto>();

        this.productoRepository.buscarPorNombre(id);
        log.info("Total en lista {}", lstProduct.stream().count());

        return lstProduct;
    }

   public String getOneProduct(Long id) {

        Producto producto = this.productoRepository.findAllById(id);

        String nombre = producto.get().getFull;
    }*/
    public List<Producto> getAllProductoCustomv1(String nombre, double precio){
        return productoRepository.findByPrecioGreaterThan(precio);

    }
}
