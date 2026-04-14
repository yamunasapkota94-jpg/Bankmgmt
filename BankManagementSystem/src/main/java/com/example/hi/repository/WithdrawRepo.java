package com.example.hi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hi.model.Withdraw;

public interface WithdrawRepo extends JpaRepository<Withdraw,Integer> {

}
