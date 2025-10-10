package com.finguard.app.web;

import com.finguard.app.model.ExpenseRecord;
import com.finguard.app.model.InvestmentRecord;
import com.finguard.app.repo.ExpenseRepository;
import com.finguard.app.repo.InvestmentRepository;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.time.LocalDate;
import java.util.List;

@RestController
public class ExpenseInvestmentController {
    private final ExpenseRepository expenseRepository;
    private final InvestmentRepository investmentRepository;
    private final com.finguard.app.service.InputService inputService;

    public ExpenseInvestmentController(ExpenseRepository expenseRepository, InvestmentRepository investmentRepository, com.finguard.app.service.InputService inputService) {
        this.expenseRepository = expenseRepository;
        this.investmentRepository = investmentRepository;
        this.inputService = inputService;
    }

    @GetMapping("/api/expenses")
    public List<ExpenseRecord> listExpenses() {
        return expenseRepository.findAll();
    }

    public static class CreateExpenseRequest {
        public double amount;
        public String category;
        public String description;
        public String date; // ISO yyyy-MM-dd
    }

    @PostMapping(value = "/api/expenses", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ExpenseRecord createExpense(@RequestBody CreateExpenseRequest req) {
        var rec = expenseRepository.insert(req.amount, req.category, req.description, LocalDate.parse(req.date));
        inputService.broadcastExpense(rec);
        return rec;
    }

    @GetMapping("/api/investments")
    public List<InvestmentRecord> listInvestments() {
        return investmentRepository.findAll();
    }

    public static class CreateInvestmentRequest {
        public String name;
        public double amount;
        public Double returnPercent;
        public String type;
    }

    @PostMapping(value = "/api/investments", consumes = MediaType.APPLICATION_JSON_VALUE)
    public InvestmentRecord createInvestment(@RequestBody CreateInvestmentRequest req) {
        var rec = investmentRepository.insert(req.name, req.amount, req.returnPercent, req.type);
        inputService.broadcastInvestment(rec);
        return rec;
    }

    @DeleteMapping("/api/expenses/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable("id") Long id) {
        boolean deleted = expenseRepository.deleteById(id);
        if (deleted) {
            inputService.broadcastExpenseDeleted(id);
            return ResponseEntity.ok("Expense deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/api/investments/{id}")
    public ResponseEntity<String> deleteInvestment(@PathVariable("id") Long id) {
        boolean deleted = investmentRepository.deleteById(id);
        if (deleted) {
            inputService.broadcastInvestmentDeleted(id);
            return ResponseEntity.ok("Investment deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }
}


