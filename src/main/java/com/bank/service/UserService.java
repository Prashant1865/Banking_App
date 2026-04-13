package com.bank.service;

import com.bank.entity.User;

public interface UserService 
{
	int createUser(User user);
	User getUser(String userid);
}
