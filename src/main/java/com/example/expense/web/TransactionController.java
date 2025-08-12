package com.example.expense.web;
import com.example.expense.entity.Transaction;
import com.example.expense.repo.TransactionRepo;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionRepo repo;
    public TransactionController(TransactionRepo repo) {this.repo = repo;}

    @GetMapping public List<Transaction> list() {return repo.findAll();}
    @PostMapping public Transaction create(@RequestBody Transaction t) {return repo.save(t);}
    @GetMapping("/total") public BigDecimal total() {return repo.total();}
}
