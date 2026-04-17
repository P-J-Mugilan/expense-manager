package com.mugilan.expense_manager.controller;

import com.mugilan.expense_manager.dto.ExpenseRequest;
import com.mugilan.expense_manager.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expenses")
@AllArgsConstructor
public class ExpenseController {


    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<?> addExpense(
            @Valid @RequestBody ExpenseRequest request,
            @RequestParam Long userId) {

        return ResponseEntity.ok(expenseService.addExpense(request, userId));
    }

    @GetMapping
    public ResponseEntity<?> getExpenses(@RequestParam Long userId) {
        return ResponseEntity.ok(expenseService.getExpenses(userId));
    }
}
