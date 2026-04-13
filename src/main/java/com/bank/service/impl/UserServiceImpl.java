package com.bank.service.impl;

import org.springframework.stereotype.Service;

import com.bank.entity.Account;
import com.bank.entity.User;
import com.bank.repository.AccountRepository;
import com.bank.repository.UserRepository;
import com.bank.service.UserService;

@Service
public class UserServiceImpl implements UserService 
{
	private UserRepository userRepository;
	private AccountRepository accountRepository;
	public UserServiceImpl(UserRepository userRepository, AccountRepository accountRepository) 
	{
		this.userRepository = userRepository;
		this.accountRepository = accountRepository;
	}
	public int createUser(User user) 
	{
		userRepository.save(user);
		Account account=new Account();
		account.setUserid(user.getUserid());
		accountRepository.save(account);
		return account.getAccountno();
	}
	public User getUser(String userid) 
	{
		User user=userRepository.findById(userid).orElse(null);
		return user;
	}
}
