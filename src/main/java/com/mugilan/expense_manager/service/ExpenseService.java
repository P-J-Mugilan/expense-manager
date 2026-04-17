package com.mugilan.expense_manager.service;

import com.mugilan.expense_manager.dto.ExpenseRequest;
import com.mugilan.expense_manager.model.Expense;
import com.mugilan.expense_manager.model.User;
import com.mugilan.expense_manager.repository.ExpenseRepository;
import com.mugilan.expense_manager.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ExpenseService {


    private final ExpenseRepository expenseRepository;


    private final UserRepository userRepository;

    public Expense addExpense(ExpenseRequest request, Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Expense expense = new Expense();
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDate(request.getDate());
        expense.setDescription(request.getDescription());
        expense.setUser(user);

        return expenseRepository.save(expense);
    }

    public List<Expense> getExpenses(Long userId) {
        return expenseRepository.findByUserId(userId);
    }
}