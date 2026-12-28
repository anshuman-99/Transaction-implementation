package com.transaction.MoneyDeduct.controllerr;

import com.transaction.MoneyDeduct.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    @Autowired
    private WalletService walletService;

    @PostMapping("/transfer")
    public String transfer(@RequestParam Long senderId,
                            @RequestParam Long receiverId,
                            @RequestParam Double amount){
        try {
            walletService.transfer(senderId,receiverId,amount);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Transfer completed....";
    }
}
