package com.github.freddy.controllers;

import com.github.freddy.dtos.RequestProductDTO;
import com.github.freddy.dtos.ResponseProductDTO;
import com.github.freddy.services.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
@Validated //ativa a validação nos parâmetros
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ResponseProductDTO> save(
            @Valid @RequestBody RequestProductDTO requestProductDTO
    ) {
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(productService.saveProduct(requestProductDTO));
    }

    @GetMapping
    public ResponseEntity<Page<ResponseProductDTO>> findAll(
            @Min(0)@RequestParam(defaultValue = "0") int page,
            @Min(1) @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.findAllProducts(page, size));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ResponseProductDTO>> searchProduct(
            @NotBlank(message = "O nome nao pode ser nulo")
            @RequestParam(name = "name", required = true)
            String name,
            @RequestParam(defaultValue = "0", required = false)
            @Min(0)
            int page,
            @Min(1)
            @RequestParam(defaultValue = "10", required = false)
            int size
    ) {

        return ResponseEntity.ok(productService.searchProducts(name, page, size));
    }

    @GetMapping("/{id}")
    public  ResponseEntity<ResponseProductDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.findProduct(id));
    }



    @PutMapping("/{id}")
    public ResponseEntity<ResponseProductDTO> update(
            @PathVariable UUID id,
            @Valid @RequestBody RequestProductDTO productModel
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.updateProduct(id, productModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
