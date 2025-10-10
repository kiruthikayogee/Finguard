package com.finguard.app.model;

import java.time.OffsetDateTime;

public class InvestmentRecord {
    private Long id;
    private String name;
    private Double amount;
    private Double returnPercent;
    private String type;
    private OffsetDateTime createdAt;

    public InvestmentRecord() {}

    public InvestmentRecord(Long id, String name, Double amount, Double returnPercent, String type, OffsetDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.returnPercent = returnPercent;
        this.type = type;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public Double getReturnPercent() { return returnPercent; }
    public void setReturnPercent(Double returnPercent) { this.returnPercent = returnPercent; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}








