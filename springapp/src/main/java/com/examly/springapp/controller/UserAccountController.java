package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.service.UserAccountService;
@RestController
@RequestMapping("/api/users")
public class UserAccountController {

    @Autowired
    private UserAccountService userAccountService;

    @PostMapping
    public UserAccount addUser(@RequestBody UserAccount userAccount) {
        return userAccountService.addUserAccount(userAccount);
    }
}
