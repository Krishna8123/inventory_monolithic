package com.inventory.inventory_monolith.Repository;

import com.inventory.inventory_monolith.Model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
