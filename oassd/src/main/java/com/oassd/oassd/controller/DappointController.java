package com.oassd.oassd.controller;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.oassd.oassd.Entity.DasRegistration;
import com.oassd.oassd.Repositary.RegRepositary;

@Controller
public class DappointController {
	@Autowired
	RegRepositary regrepository;
	@RequestMapping("index")
	public String index() {
		return "index";
	}
	
	@RequestMapping("registration")
	public String registration() {
		return "registration";
	}
	@RequestMapping("admin/login")
	public String adminlogin() {
		return "admin/login";
	}
	@PostMapping("/register")
	public String register(@ModelAttribute("dasregistration") DasRegistration dasregistration, Model model) {
		String PEncode = BCrypt.hashpw(dasregistration.getPassword(),BCrypt.gensalt(12));
		dasregistration.setPassword(PEncode);
		dasregistration.setType("admin");
		dasregistration.setStatus(1);
		regrepository.save(dasregistration);
		model.addAttribute("msg","Registered Sucessfully");
		return "registration";
	}
	@PostMapping("/login")
	public String login(@ModelAttribute("dasregistration") DasRegistration dasregistration , Model model) {
		DasRegistration dbusers = regrepository.findByUsername((dasregistration.getUsername()));
		Boolean isPasswordMatch=BCrypt.checkpw(dasregistration.getPassword(), dbusers.getPassword());
		if(isPasswordMatch)
			return "admin/dashboard";
		else
			model.addAttribute("msg","Invalid Username or PAssword");
		return "admin/login";
}
@GetMapping("/dashboard")
public String dash() {
	return "admin/dashboard";
}
}

