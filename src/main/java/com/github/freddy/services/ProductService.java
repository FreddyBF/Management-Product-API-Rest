package com.github.freddy.services;

import com.github.freddy.dtos.RequestProductDTO;
import com.github.freddy.dtos.ResponseProductDTO;
import com.github.freddy.exceptions.ResourceNotFoundException;
import com.github.freddy.mapper.ProductMapper;
import com.github.freddy.model.ProductModel;
import com.github.freddy.repositories.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ResponseProductDTO saveProduct(RequestProductDTO requestProductDTO) {
        ProductModel productModel = productMapper.toEntity(requestProductDTO);
        return productMapper.toDTO(productRepository.save(productModel));
    }

    public Page<ResponseProductDTO> findAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductModel> products = productRepository.findAll(pageable);
        Page<ResponseProductDTO> responseProductDTOPage = products.map(productMapper::toDTO);
        return responseProductDTOPage;
    }

    public Page<ResponseProductDTO> searchProducts(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductModel> products = productRepository.findByNameIgnoreCaseContaining(name, pageable);
        return products.map(productMapper::toDTO);
    }

    public ResponseProductDTO findProduct(UUID id)  {
        var productModel = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return productMapper.toDTO(productModel);

    }

    public void deleteProduct(UUID id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }
        productRepository.deleteById(id);
    }

    public ResponseProductDTO updateProduct(UUID id, RequestProductDTO request) {
        ProductModel existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (request.name() != null) {
            existing.setName(request.name());
        }
        if (request.price() != null) {
            existing.setPrice(request.price());
        }
        return productMapper.toDTO(productRepository.save(existing));
    }
}
