package com.finguard.app.service;

import com.finguard.app.model.InputRecord;
import com.finguard.app.model.ExpenseRecord;
import com.finguard.app.model.InvestmentRecord;
import com.finguard.app.repo.InputRepository;
import com.finguard.app.repo.ExpenseRepository;
import com.finguard.app.repo.InvestmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class InputService {
    private final InputRepository inputRepository;
    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();
    private final ExpenseRepository expenseRepository;
    private final InvestmentRepository investmentRepository;

    public InputService(InputRepository inputRepository, ExpenseRepository expenseRepository, InvestmentRepository investmentRepository) {
        this.inputRepository = inputRepository;
        this.expenseRepository = expenseRepository;
        this.investmentRepository = investmentRepository;
    }

    @PostConstruct
    public void init() {
        inputRepository.createTableIfNotExists();
        expenseRepository.createTableIfNotExists();
        investmentRepository.createTableIfNotExists();
    }

    public List<InputRecord> listAll() {
        return inputRepository.findAll();
    }

    public InputRecord add(String name, Double amount) {
        InputRecord saved = inputRepository.insert(name, amount);
        broadcast(saved);
        return saved;
    }

    public SseEmitter subscribe() {
        SseEmitter emitter = new SseEmitter(0L);
        emitters.add(emitter);
        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        try {
            emitter.send(SseEmitter.event().name("init").data("connected"));
        } catch (IOException ignored) {}
        return emitter;
    }

    private void broadcast(InputRecord record) {
        List<SseEmitter> dead = new CopyOnWriteArrayList<>();
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name("new-record").data(record));
            } catch (IOException e) {
                dead.add(emitter);
            }
        }
        emitters.removeAll(dead);
    }

    public void broadcastExpense(ExpenseRecord record) {
        List<SseEmitter> dead = new CopyOnWriteArrayList<>();
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name("new-expense").data(record));
            } catch (IOException e) {
                dead.add(emitter);
            }
        }
        emitters.removeAll(dead);
    }

    public void broadcastInvestment(InvestmentRecord record) {
        List<SseEmitter> dead = new CopyOnWriteArrayList<>();
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name("new-investment").data(record));
            } catch (IOException e) {
                dead.add(emitter);
            }
        }
        emitters.removeAll(dead);
    }

    public void broadcastExpenseDeleted(Long id) {
        List<SseEmitter> dead = new CopyOnWriteArrayList<>();
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name("expense-deleted").data(id));
            } catch (IOException e) {
                dead.add(emitter);
            }
        }
        emitters.removeAll(dead);
    }

    public void broadcastInvestmentDeleted(Long id) {
        List<SseEmitter> dead = new CopyOnWriteArrayList<>();
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name("investment-deleted").data(id));
            } catch (IOException e) {
                dead.add(emitter);
            }
        }
        emitters.removeAll(dead);
    }

    public boolean deleteInput(Long id) {
        boolean deleted = inputRepository.deleteById(id);
        if (deleted) {
            broadcastInputDeleted(id);
        }
        return deleted;
    }

    public void broadcastInputDeleted(Long id) {
        List<SseEmitter> dead = new CopyOnWriteArrayList<>();
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name("input-deleted").data(id));
            } catch (IOException e) {
                dead.add(emitter);
            }
        }
        emitters.removeAll(dead);
    }
}


