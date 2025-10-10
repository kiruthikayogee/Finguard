package com.finguard.app.model;

import java.time.OffsetDateTime;

public class InputRecord {
    private Long id;
    private String name;
    private Double amount;
    private OffsetDateTime createdAt;

    public InputRecord() {}

    public InputRecord(Long id, String name, Double amount, OffsetDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }
}








