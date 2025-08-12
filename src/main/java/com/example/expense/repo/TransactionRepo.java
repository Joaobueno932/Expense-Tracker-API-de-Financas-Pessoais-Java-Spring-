package com.example.expense.repo;
import com.example.expense.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
public interface TransactionRepo extends JpaRepository<Transaction, Long> {
    @Query("select coalesce(sum(t.amount),0) from Transaction t")
    BigDecimal total();
}
