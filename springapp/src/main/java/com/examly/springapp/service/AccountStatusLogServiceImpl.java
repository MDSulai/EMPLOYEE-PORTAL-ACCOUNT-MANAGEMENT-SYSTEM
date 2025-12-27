package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {

    @Autowired
    private AccountStatusLogRepo accountStatusLogRepo;

    @Override
    public AccountStatusLog addAccountStatusLog(AccountStatusLog log) {
        return accountStatusLogRepo.save(log);
    }

    @Override
    public List<AccountStatusLog> getAllAccountStatusLogs() {
        return (List<AccountStatusLog>) accountStatusLogRepo.findAll();
    }

    @Override
    public AccountStatusLog getAccountStatusLogById(Integer id) {
        return accountStatusLogRepo.findById(id).orElse(null);
    }

    @Override
    public AccountStatusLog updateAccountStatusLog(AccountStatusLog log) {
        return accountStatusLogRepo.save(log);
    }
}
