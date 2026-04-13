package com.bank.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.TransactionInfo;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;
import com.bank.service.AccountService;
import com.bank.utility.DateTimeUtility;

@Service
public class AccountServiceImpl implements AccountService 
{
	@Autowired private AccountRepository accountRepository;
	@Autowired private TransactionRepository transactionRepository;
	@Autowired private DateTimeUtility dateTime;
	
	public int getAmount(int accountNo) 
	{
		int amount=accountRepository.findAmount(accountNo);
		return amount;
	}

	public TransactionInfo depositAmount(int amount, int accountNo) 
	{
		//Updating amount
		accountRepository.updateAmount(amount,accountNo);
		//Saving statement into TransactionInfo
		TransactionInfo transaction=new TransactionInfo();
		transaction.setFromAccount(accountNo);
		transaction.setToAccount(accountNo);
		transaction.setAmount(amount);
		transaction.setType("Credit");
		transaction.setDate(dateTime.getCurrentDate());
		transaction.setTime(dateTime.getCurrentTime());
		transactionRepository.save(transaction);
		return transaction;
	}

	public TransactionInfo withdrawAmount(int amount, int accountNo) 
	{
		//Updating amount
		accountRepository.updateAmount(-amount,accountNo);
		//Saving statement into TransactionInfo
		TransactionInfo transaction=new TransactionInfo();
		transaction.setFromAccount(accountNo);
		transaction.setToAccount(accountNo);
		transaction.setAmount(amount);
		transaction.setType("Debit");
		transaction.setDate(dateTime.getCurrentDate());
		transaction.setTime(dateTime.getCurrentTime());
		transactionRepository.save(transaction);
		return transaction;	
	}

	public List<TransactionInfo> getStatements(int userAccountNo) 
	{
		return transactionRepository.findByFromAccount(userAccountNo);
	}
}
