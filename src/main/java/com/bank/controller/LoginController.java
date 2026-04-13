package com.bank.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bank.entity.User;
import com.bank.repository.AccountRepository;
import com.bank.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class LoginController 
{
	@Autowired private UserService userService;
	@Autowired private AccountRepository accountRepository;
	
	@GetMapping("/login")
	public String getLoginFormView()
	{
		return "redirect:/";
	}
	@GetMapping("/registration")
	public String getRegistrationFormView(Model model)
	{
		model.addAttribute("maxDob", LocalDate.now().minusYears(18));
        model.addAttribute("minDob", LocalDate.now().minusYears(100));
		return "user/registration/registration-form";
	}
	@PostMapping("/registration.do")
	public String userRegistration(User user,Model model)
	{
		int accountno=userService.createUser(user);
		model.addAttribute("accountno",accountno);
		return "user/registration/registration-success";
	}
	@PostMapping("/login.do")
	public String userlogin(String userid,String password,Model model,HttpSession session)
	{
		User user=userService.getUser(userid);
		if(user==null)
		{
			model.addAttribute("userid", userid);
			model.addAttribute("msg", "Entered userid does not exist!");
			return "user/login/login-form";
		}
		//If user exists then match password with db password
		if(!password.equals(user.getPassword()))
		{
			model.addAttribute("userid", userid);
			model.addAttribute("msg", "Entered password is wrong!");
			return "user/login/login-form";
		}
		//If user exists and password matches then redirect to the home page
		String fullName=user.getFirstname()+" "+user.getLastname();
		session.setAttribute("userName", fullName);
		int account=accountRepository.getAccountNo(userid);
		session.setAttribute("userAccountNo",account);
		session.setMaxInactiveInterval(30);
		return "redirect:/";
	}
	@GetMapping("/logout.do")
	public String logout(HttpSession session,Model model)
	{
		model.addAttribute("userName", session.getAttribute("userName"));
		session.invalidate();
		return "user/login/logout-success";
	}
}
