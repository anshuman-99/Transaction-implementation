package com.transaction.MoneyDeduct.service;

import com.transaction.MoneyDeduct.entiry.User;
import com.transaction.MoneyDeduct.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServicce {
    @Autowired
    private UserRepository userRepository;

    public void debit(Long userId,Double amount){
        User user=userRepository.findById(userId).orElseThrow();
        user.setBalance(user.getBalance()-amount);
        userRepository.save(user);

    }

    public void credit(Long receiverId, Double amount) {
        User user=userRepository.findById(receiverId).orElseThrow();
        user.setBalance(user.getBalance()+amount);
        userRepository.save(user);
    }
}
