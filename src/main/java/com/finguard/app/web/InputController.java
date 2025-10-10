package com.finguard.app.web;

import com.finguard.app.model.InputRecord;
import com.finguard.app.service.InputService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@RestController
@RequestMapping("/api/inputs")
public class InputController {
    private final InputService inputService;

    public InputController(InputService inputService) {
        this.inputService = inputService;
    }

    @GetMapping
    public List<InputRecord> list() {
        return inputService.listAll();
    }

    public static class CreateInputRequest {
        public String name;
        public Double amount;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public InputRecord create(@RequestBody CreateInputRequest request) {
        return inputService.add(request.name, request.amount);
    }

    @GetMapping(path = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter stream() {
        return inputService.subscribe();
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        boolean deleted = inputService.deleteInput(id);
        if (deleted) {
            return ResponseEntity.ok("Input deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }
}








