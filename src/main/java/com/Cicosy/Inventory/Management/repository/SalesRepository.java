package com.Cicosy.Inventory.Management.repository;
import com.Cicosy.Inventory.Management.model.Sales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesRepository extends JpaRepository<Sales,Long>{
}
