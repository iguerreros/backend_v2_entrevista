package com.entrevista.api.mapper;

import com.entrevista.api.product.entity.Product;
import com.entrevista.api.product.controller.dto.ProductDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.stereotype.Component;

@Component
public interface ProductMapper {

    ProductDTO toResponseDto(ProductDTO entity);

    Product toEntity(ProductDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromDto(ProductDTO dto, @MappingTarget Product entity);
}
