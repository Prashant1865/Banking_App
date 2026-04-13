package com.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.ModelAndView;

import com.bank.entity.TransactionInfo;
import com.bank.service.AccountService;

@Controller
@RequestMapping("/user/account-services/")
public class AccountServicesController 
{
	@Autowired private AccountService accountService;
	
	@GetMapping("/view-balance")
	public ModelAndView getBalanceView(@SessionAttribute("userAccountNo") int accountNo)
	{
		int balanceAmount=accountService.getAmount(accountNo);
		ModelAndView modelAndView=new ModelAndView("services/balance/show-balance");
		modelAndView.addObject("amount", balanceAmount);
		return modelAndView;
	}
	
	//Deposit money handlers
	@GetMapping("/deposit")
	public String getDepositView()
	{
		return "services/deposit/deposit-money-form";
	}
	@GetMapping("/deposit.do")
	public String depositMoney(int amount,@SessionAttribute("userAccountNo") int accountNo,Model model)
	{
		TransactionInfo transactionInfo=accountService.depositAmount(amount,accountNo);
		model.addAttribute("transaction", transactionInfo);
		return "services/deposit/deposit-money-success";
	}
	
	//Withdraw money handlers
	@GetMapping("/withdraw")
	public String getWithdrawView()
	{
		return "services/withdraw/withdraw-money-form";
	}
	@GetMapping("/withdraw.do")
	public String withdrawMoney(int amount,@SessionAttribute("userAccountNo") int accountNo,Model model)
	{
		int balanceAmount=accountService.getAmount(accountNo);
		if(amount>balanceAmount)
		{
			model.addAttribute("amount", amount);
			model.addAttribute("msg", "You do not have sufficient amount!");
			return "services/withdraw/withdraw-money-form";
		}
		TransactionInfo transactionInfo=accountService.withdrawAmount(amount,accountNo);
		model.addAttribute("transaction", transactionInfo);
		return "services/withdraw/withdraw-money-success";
	}
	
	//Handler to get statement list
	@GetMapping("/view-statements")
	public String getStatementView(@SessionAttribute int userAccountNo,Model model)
	{
		List<TransactionInfo> statements=accountService.getStatements(userAccountNo);
		model.addAttribute("statementList", statements);
		return "services/statement/show-statements";
	}
}
