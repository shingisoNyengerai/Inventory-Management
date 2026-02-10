package com.Cicosy.Inventory.Management.repository;
import com .Cicosy.Inventory.Management.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository  extends JpaRepository<Product,Long>{

}
