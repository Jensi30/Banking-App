package com.example.Banking_App.Controller;

import com.example.Banking_App.Modal.Bank;
import com.example.Banking_App.Servies.BankServies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("bank")
public class BankController {
    @Autowired
   private BankServies bankServies;

    @PostMapping("/save")
    public void save(@RequestBody Bank bank){
        bankServies.save(bank);
    }

    @PutMapping("/withdrow")
    public String withdrow(@RequestParam long acc_no,@RequestParam int amount){
        return bankServies.withdrow(acc_no,amount);
    }
    @GetMapping("/getbalance")
    public Bank getbalance(@Param(value = "acc_no")Integer acc_no){
        return bankServies.getbalance(acc_no);
    }
    @PutMapping("/deposit")
    public String deposit(@RequestParam long acc_no,@RequestParam int amount){
        return bankServies.deposit(acc_no,amount);
    }
    @PutMapping("/transfer")
    public String transfer(@RequestParam long acc_no1,@RequestParam long acc_no2,int amount){
        return bankServies.transfer(acc_no1,acc_no2,amount);
    }

}
