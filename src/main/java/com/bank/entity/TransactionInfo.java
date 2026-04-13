package com.bank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transactions")
public class TransactionInfo 
{
	@Id
	@GeneratedValue(generator = "t_sequence")
	@SequenceGenerator(name = "t_sequence",initialValue = 123456,allocationSize = 1)
	private int tid;
	private int fromAccount;
	private int amount;
	private String type;
	private String date;
	private String time;
	private int toAccount;
	public int getTid() {
		return tid;
	}
	public int getFromAccount() {
		return fromAccount;
	}
	public void setFromAccount(int fromAccount) {
		this.fromAccount = fromAccount;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public int getToAccount() {
		return toAccount;
	}
	public void setToAccount(int toAccount) {
		this.toAccount = toAccount;
	}
	public void setTid(int tid) {
		this.tid = tid;
	}
	
}
