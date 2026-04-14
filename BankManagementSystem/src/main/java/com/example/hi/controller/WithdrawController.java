package com.example.hi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.hi.model.Withdraw;
import com.example.hi.repository.WithdrawRepo;

@Controller
public class WithdrawController {
	@Autowired
	private WithdrawRepo wrepo;
	@GetMapping("/Withdraw")
	public String with() {
		return"Withdraw";
	}
		@PostMapping("/Withdraw")
		public String powith(@ModelAttribute Withdraw withdraw) {
			wrepo.save(withdraw);
			return"Withdraw";
		}
	}


