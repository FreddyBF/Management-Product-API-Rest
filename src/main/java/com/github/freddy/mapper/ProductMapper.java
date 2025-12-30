package com.github.freddy.mapper;

import com.github.freddy.dtos.RequestProductDTO;
import com.github.freddy.dtos.ResponseProductDTO;
import com.github.freddy.model.ProductModel;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ProductMapper {

    public ProductModel toEntity(RequestProductDTO requestProductDTO) {
        return new ProductModel(
                null,
                requestProductDTO.name(),
                requestProductDTO.price()
        );
    }

    public ResponseProductDTO toDTO(ProductModel productModel) {
        return new ResponseProductDTO(
                productModel.getId(),
                productModel.getName(),
                null,
                productModel.getPrice()
        );
    }
}
