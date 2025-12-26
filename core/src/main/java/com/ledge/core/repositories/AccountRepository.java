package com.ledge.core.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ledge.core.models.Account;


@Repository
public interface AccountRepository extends JpaRepository<Account, Long>{
  
}

// notes
// <Account, Long> tells Spring to manage Account objects with Long IDs