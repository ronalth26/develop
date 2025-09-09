package com.example.demo.util;

import com.example.demo.dto.ProductDTO;
import com.example.demo.repository.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductMapper  {

    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "precio", target = "precio")
    ProductDTO productDTOToProductDTO(Producto producto);

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "precio", target = "precio")
    Producto productoToProducto(ProductDTO producto);
}
