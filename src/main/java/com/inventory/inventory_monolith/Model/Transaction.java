package com.inventory.inventory_monolith.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // IN or OUT
    private Integer quantity;
    private LocalDateTime date;

    @ManyToOne
    private Item item;

    @ManyToOne
    private Supplier supplier;

    public Transaction(Long id, String type, Integer quantity, LocalDateTime date, Item item, Supplier supplier) {
        this.id = id;
        this.type = type;
        this.quantity = quantity;
        this.date = date;
        this.item = item;
        this.supplier = supplier;
    }
    public Transaction() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}
