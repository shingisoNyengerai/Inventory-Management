package com.Cicosy.Inventory.Management.Service;
import com.Cicosy.Inventory.Management.model.Supplier;
import com.Cicosy.Inventory.Management.repository.SupplierRepository;

import java.util.List;

public  interface SupplierService {
    List<Supplier> getAllSuppliers();
    void saveSupplier(Supplier supplier);
    Supplier getSupplierById(long Id);
    void deleteSupplierById(long id);

}
