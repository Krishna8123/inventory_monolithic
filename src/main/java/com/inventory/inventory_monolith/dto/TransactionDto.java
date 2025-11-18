package com.inventory.inventory_monolith.dto;

public class TransactionDto {

    private String type; // IN or OUT
    private Long itemId;
    private Long supplierId;
    private Integer quantity;

    public TransactionDto() {}

    public TransactionDto(String type, Long itemId, Long supplierId, Integer quantity) {
        this.type = type;
        this.itemId = itemId;
        this.supplierId = supplierId;
        this.quantity = quantity;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public Long getSupplierId() { return supplierId; }
    public void setSupplierId(Long supplierId) { this.supplierId = supplierId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

}
