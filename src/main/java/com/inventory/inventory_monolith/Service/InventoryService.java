package com.inventory.inventory_monolith.Service;

import com.inventory.inventory_monolith.Model.Item;
import com.inventory.inventory_monolith.Model.Supplier;
import com.inventory.inventory_monolith.Model.Transaction;
import com.inventory.inventory_monolith.Repository.ItemRepository;
import com.inventory.inventory_monolith.Repository.SupplierRepository;
import com.inventory.inventory_monolith.Repository.TransactionRepository;
import com.inventory.inventory_monolith.dto.TransactionDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class InventoryService {

    private final ItemRepository itemRepo;
    private final SupplierRepository supplierRepo;
    private final TransactionRepository txRepo;

    public InventoryService(ItemRepository itemRepo, SupplierRepository supplierRepo, TransactionRepository txRepo) {
        this.itemRepo = itemRepo;
        this.supplierRepo = supplierRepo;
        this.txRepo = txRepo;
    }

    public Transaction recordTransaction(TransactionDto dto) {

        // fetch item
        Item item = itemRepo.findById(dto.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found"));

        // fetch supplier only if supplierId is provided
        Supplier supplier = null;
        if (dto.getSupplierId() != null) {
            supplier = supplierRepo.findById(dto.getSupplierId())
                    .orElseThrow(() -> new RuntimeException("Supplier not found"));
        }

        // update inventory based on transaction type
        if ("IN".equalsIgnoreCase(dto.getType())) {
            item.setQuantity(item.getQuantity() + dto.getQuantity());
        } else if ("OUT".equalsIgnoreCase(dto.getType())) {
            if (item.getQuantity() < dto.getQuantity()) {
                throw new RuntimeException("Insufficient stock");
            }
            item.setQuantity(item.getQuantity() - dto.getQuantity());
        } else {
            throw new RuntimeException("Invalid transaction type. Use IN or OUT.");
        }

        // save updated item
        itemRepo.save(item);

        // create and save transaction
        Transaction tx = new Transaction(
                null,
                dto.getType(),
                dto.getQuantity(),
                LocalDateTime.now(),
                item,
                supplier
        );

        return txRepo.save(tx);
    }
}
