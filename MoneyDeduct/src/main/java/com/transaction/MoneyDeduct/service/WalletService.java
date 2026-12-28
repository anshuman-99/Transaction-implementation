package com.transaction.MoneyDeduct.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WalletService {
    @Autowired
    private UserServicce userServicce;
    @Transactional
    public void transfer(Long senderId, Long receiverId, Double amount) {
        userServicce.debit(senderId,amount);
        userServicce.credit(receiverId,amount);
    }
}
