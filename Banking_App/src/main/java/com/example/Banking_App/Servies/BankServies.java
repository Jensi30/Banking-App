package com.example.Banking_App.Servies;

import com.example.Banking_App.Modal.Bank;
import com.example.Banking_App.Repository.BankRepoitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BankServies {
    @Autowired

   private BankRepoitory bankRepoitory;
    public void save(Bank bank) {
        bank.setAcc_no(NumberGenrate.genretedAccountNo());
        bankRepoitory.save(bank);
    }
    public Bank getbalance(long acc_no){
        Bank bank=bankRepoitory.findById((int) acc_no).get();
        return bankRepoitory.save(bank);
    }

    public String withdrow(long acc_no,int amount) {
        Bank bank=bankRepoitory.findById((int) acc_no).get();
        if(bank.getBalance()-amount<10000){
            return "not allow withdrow";
        }
        else {
            bank.setBalance(bank.getBalance()-amount);
            bankRepoitory.save(bank);
            return "withdrow successfully";
        }
    }
    public String deposit(long acc_no,int amount){
        Bank bank=bankRepoitory.findById((int) acc_no).get();
        bank.setBalance(bank.getBalance()+amount);
        bankRepoitory.save(bank);
        return "deposit successfully";
    }
    public String transfer(long acc_no1,long acc_no2,int amount){
      Bank frombank=bankRepoitory.findById((int)acc_no1).get();
      Bank tobank=bankRepoitory.findById((int)acc_no2).get();
      frombank.setBalance(frombank.getBalance()-amount);
      tobank.setBalance(tobank.getBalance()+amount);
        bankRepoitory.save(frombank);
        bankRepoitory.save(tobank);
        return "transfer successfully";

    }
}
