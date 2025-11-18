package com.inventory.inventory_monolith.Controller;

import com.inventory.inventory_monolith.Model.Transaction;
import com.inventory.inventory_monolith.Service.InventoryService;
import com.inventory.inventory_monolith.dto.TransactionDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final InventoryService service;

    public TransactionController(InventoryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Transaction> recordTransaction(@RequestBody TransactionDto dto) {
        Transaction tx = service.recordTransaction(dto);
        return ResponseEntity.ok(tx);
    }
}
