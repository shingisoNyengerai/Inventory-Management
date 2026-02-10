package com.Cicosy.Inventory.Management.Service;
import com.Cicosy.Inventory.Management.model.Sales;
import com.Cicosy.Inventory.Management.repository.SalesRepository;
import java.util.List;

public interface SalesService {
    List <Sales > getAllSuppliers(Long Id);
    void saveSales(Sales sale);
   Sales findProductById(long Id);
 void deleteProductById(long Id);
}
