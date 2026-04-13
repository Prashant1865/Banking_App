package com.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bank.entity.Account;

import jakarta.transaction.Transactional;

public interface AccountRepository extends JpaRepository<Account, Integer> 
{
	@Query("select accountno from Account where userid=:arg")
	int getAccountNo(@Param("arg") String userid);

	@Query("select amount from Account where accountno=:arg")
	int findAmount(@Param("arg") int accountNo);

	@Modifying
	@Transactional
	@Query("update Account set amount=amount+:arg1 where accountno=:arg2")
	void updateAmount(@Param("arg1") int amount,@Param("arg2") int accountNo);
}
