package com.finguard.app.model;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public class ExpenseRecord {
    private Long id;
    private Double amount;
    private String category;
    private String description;
    private LocalDate date;
    private OffsetDateTime createdAt;

    public ExpenseRecord() {}

    public ExpenseRecord(Long id, Double amount, String category, String description, LocalDate date, OffsetDateTime createdAt) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}








