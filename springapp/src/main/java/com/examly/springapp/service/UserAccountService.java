package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.UserAccount;

public interface UserAccountService {

    UserAccount addUserAccount(UserAccount userAccount);

    List<UserAccount> getAllUserAccounts();

    UserAccount getUserAccountById(Integer id);

    UserAccount updateUserAccount(Integer id, UserAccount userAccount);
}
