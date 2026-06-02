package com.payflow.payflow.controller;

import com.payflow.payflow.dtos.ProductRequestDto;
import com.payflow.payflow.dtos.ProductResponseDto;
import com.payflow.payflow.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;


    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponseDto>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        Pageable pageable  = PageRequest.of(page, size);
        Page<ProductResponseDto> productResponseDtos = productService.getProducts(pageable);

        return ResponseEntity.ok(productResponseDtos);
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto productRequestDto){
        ProductResponseDto productResponseDto = productService.createProduct(productRequestDto);
        return ResponseEntity.status(201).body(productResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProduct(@PathVariable Long id){
        ProductResponseDto productResponseDto = productService.getProductById(id);
        return ResponseEntity.ok(productResponseDto);
    }

    @PutMapping("{id}")
    public  ResponseEntity<ProductResponseDto> modifyProduct(@PathVariable Long id, @RequestBody ProductRequestDto productRequestDto){
        ProductResponseDto productResponseDto = productService.modifyProductById(
                id, productRequestDto
        );
        return  ResponseEntity.ok(productResponseDto);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<ProductResponseDto> deleteProduct(@PathVariable Long id){
        productService.deleteProductById(id);
        return ResponseEntity.noContent().build();
    }

}
