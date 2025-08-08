package com.example.Banking_App.Repository;

import com.example.Banking_App.Modal.Bank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankRepoitory extends JpaRepository<Bank,Integer> {
}
