package com.example.hi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hi.model.Deposit;

public interface DepositRepo  extends JpaRepository<Deposit,Integer>{

}
