package com.bank.service;

import java.util.List;

import com.bank.entity.TransactionInfo;

public interface AccountService 
{
	int getAmount(int accountNo);
	TransactionInfo depositAmount(int amount, int accountNo);
	TransactionInfo withdrawAmount(int amount, int accountNo);
	List<TransactionInfo> getStatements(int userAccountNo);
}
