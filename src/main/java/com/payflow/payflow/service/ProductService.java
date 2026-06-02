package com.payflow.payflow.service;

import com.payflow.payflow.dtos.ProductRequestDto;
import com.payflow.payflow.dtos.ProductResponseDto;
import com.payflow.payflow.exceptions.ProductNotFoundException;
import com.payflow.payflow.model.Product;
import com.payflow.payflow.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Page<ProductResponseDto> getProducts(Pageable pageable){
        return productRepository.findAll(pageable).map(
                product -> new ProductResponseDto(
                        product.getId(),
                        product.getName(),
                        product.getPrice(),
                        product.getDevise(),
                        product.isAvailable()
                )
        );
    }

    public  ProductResponseDto createProduct(ProductRequestDto productRequestDto){
        Product product = new Product(productRequestDto.getName(), productRequestDto.getPrice());
        Product saved = productRepository.save(product);
        return new ProductResponseDto(
                saved.getId(),
                saved.getName(),
                saved.getPrice(),
                saved.getDevise(),
                saved.isAvailable()
        );
    }

    public ProductResponseDto getProductById(Long id){
        Product product = productRepository.findById(id).orElseThrow(
                ()-> new ProductNotFoundException(id)
        );
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getDevise(),
                product.isAvailable()
        );
    }

    public ProductResponseDto modifyProductById(Long id, ProductRequestDto productRequestDto){
        Product product = productRepository.findById(id).orElseThrow(
                ()-> new ProductNotFoundException(id)
        );
        product.setName(productRequestDto.getName());
        product.setPrice(productRequestDto.getPrice());
        Product saved = productRepository.save(product);
        return new ProductResponseDto(
                saved.getId(),
                saved.getName(),
                saved.getPrice(),
                saved.getDevise(),
                saved.isAvailable()
        );
    }

    public void deleteProductById(Long id){
        Product product = productRepository.findById(id).orElseThrow(
                ()-> new ProductNotFoundException(id)
        );
        productRepository.deleteById(id);
    }
}
