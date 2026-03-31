package com.Zest_Company_Project.Service;

import com.Zest_Company_Project.DTO.ProductDto;
import com.Zest_Company_Project.Entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IProductService {

    Product createProduct(ProductDto dto);

    Product getProduct(Long id);

    Page<Product> getAllProducts(Pageable pageable);

    Product updateProduct(Long id,ProductDto dto);

    void deleteProduct(Long id);
}
