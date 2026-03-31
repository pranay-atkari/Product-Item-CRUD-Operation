package com.Zest_Company_Project.Service;

import com.Zest_Company_Project.DTO.ProductDto;
import com.Zest_Company_Project.Entity.Product;
import com.Zest_Company_Project.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;

    @Override
    public Product createProduct(ProductDto dto){
        log.debug("Creating product with name: {}", dto.getProductName());


        Product product=new Product();

        product.setProductName(dto.getProductName());
        product.setCreatedBy(dto.getCreatedBy());
        product.setCreatedOn(LocalDateTime.now());

        Product saved = productRepository.save(product);


        log.debug("Product saved with id: {}", saved.getId());

        return saved;
    }

    @Override
    public Product getProduct(Long id){
        log.debug("Fetching product with id: {}", id);
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public Page<Product> getAllProducts(Pageable pageable){
        log.debug("Fetching all products");

        return productRepository.findAll(pageable);
    }

    @Override
    public Product updateProduct(Long id,ProductDto dto){
        log.debug("Updating product with id: {}", id);
        Product product=getProduct(id);

        product.setProductName(dto.getProductName());
        product.setModifiedBy(dto.getCreatedBy());
        product.setModifiedOn(LocalDateTime.now());

        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id){
        log.debug("Deleting product with id: {}", id);
        Product product = getProduct(id);

        productRepository.delete(product);
    }

}
