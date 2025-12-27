package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    @Autowired
    private UserAccountRepo userAccountRepository;

    @Override
    public UserAccount addUserAccount(UserAccount userAccount) {
        return userAccountRepository.save(userAccount);
    }

    @Override
    public List<UserAccount> getAllUserAccounts() {
        return userAccountRepository.findAll();
    }

    @Override
    public UserAccount getUserAccountById(Integer id) {
        return userAccountRepository.findById(id).orElse(null);
    }

    @Override
    public UserAccount updateUserAccount(Integer id, UserAccount userAccount) {
        UserAccount existing = userAccountRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setUsername(userAccount.getUsername());
            return userAccountRepository.save(existing);
        }
        return null;
    }
}
