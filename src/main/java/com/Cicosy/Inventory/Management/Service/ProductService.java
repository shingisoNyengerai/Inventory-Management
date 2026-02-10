package com.Cicosy.Inventory.Management.Service;
import com.Cicosy.Inventory.Management.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    void saveProduct(Product product);
    Product getProductById(Long id);
    void deleteProductById(Long id);
}

