package com.Zest_Company_Project.Controller;

import com.Zest_Company_Project.DTO.ProductDto;
import com.Zest_Company_Project.Entity.Item;
import com.Zest_Company_Project.Entity.Product;
import com.Zest_Company_Project.Service.IProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {


     public final IProductService iProductService;

    @GetMapping
    public Page<Product> getAllProducts(Pageable pageable){
        log.info("API call: Get all products");
        return iProductService.getAllProducts(pageable);
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id){
        log.info("API call: Get product with id {}", id);
        return iProductService.getProduct(id);
    }

    @PostMapping
    public Product createProduct(@RequestBody ProductDto product){
        log.info("API call: Create product");
        return iProductService.createProduct(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody ProductDto product){
        log.info("API call: Update product {}", id);
        return iProductService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        log.info("API call: Delete product {}", id);
        iProductService.deleteProduct(id);
    }

   
}
