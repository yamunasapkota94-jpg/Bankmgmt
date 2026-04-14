package com.example.hi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


	@Entity
	@Table(name="withdraw")
	public class Withdraw {
		
		@Id
		@GeneratedValue
		private int id;
		private double amount;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public double getAmount() {
			return amount;
		}
		public void setAmount(double amount) {
			this.amount = amount;
		}
		
}
