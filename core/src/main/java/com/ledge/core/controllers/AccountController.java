package com.ledge.core.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ledge.core.models.Account;
import com.ledge.core.services.AccountService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
  private final AccountService accountService;

  @PostMapping
  public Account createAccount(@RequestBody Account entity) {
      return accountService.createAccount(entity);
  }
  
  @GetMapping
  public List<Account> getAllAccounts() {
      return accountService.getAllAccounts();
  }
  
}

// Notes
// @RequestMapping("/api/accounts") sets base URL
// type of arg in AccountController::createAccount is Account instead of String
//  - Spring uses a library called Jackson to parse the JSON text into a real Java object (Account)
//  - We can directly use a class here instead of a Record since we have a class that corresponds to the expected JSON.
// @PostMapping implies creation (in most usecases) and @GetMapping imples getting information, therefore both use the same exact URL instead of having @PostMapping("/createAccount") and @GetMapping("/getAllAccounts").
