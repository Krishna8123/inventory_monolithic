package com.inventory.inventory_monolith.Repository;

import com.inventory.inventory_monolith.Model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
