package com.example.demo.util;

import com.example.demo.dto.ProductDTO;
import com.example.demo.repository.Producto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-07T15:48:04-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.2 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductDTO productDTOToProductDTO(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        ProductDTO productDTO = new ProductDTO();

        productDTO.setNombre( producto.getNombre() );
        productDTO.setPrecio( producto.getPrecio() );

        return productDTO;
    }

    @Override
    public Producto productoToProducto(ProductDTO producto) {
        if ( producto == null ) {
            return null;
        }

        Producto producto1 = new Producto();

        producto1.setNombre( producto.getNombre() );
        producto1.setPrecio( producto.getPrecio() );

        return producto1;
    }
}
