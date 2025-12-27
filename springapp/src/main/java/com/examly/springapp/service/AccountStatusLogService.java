package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AccountStatusLog;

public interface AccountStatusLogService {
    AccountStatusLog addAccountStatusLog(AccountStatusLog log);
    List<AccountStatusLog> getAllAccountStatusLogs();
    AccountStatusLog getAccountStatusLogById(Integer id);
    AccountStatusLog updateAccountStatusLog(AccountStatusLog log);
}
