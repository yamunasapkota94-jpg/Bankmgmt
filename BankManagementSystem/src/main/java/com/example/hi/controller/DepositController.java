package com.example.hi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.example.hi.repository.DepositRepo;

import jakarta.servlet.http.HttpSession;

@Controller
public class DepositController {
	@Autowired
	private DepositRepo drepo;
	@GetMapping("/Deposit")
	
	public String getdop() {
		
		return"Deposit";
	}
	@PostMapping("/Deposit")
	public <Account> String postdep(@RequestParam double amount, HttpSession session) {
	
		
