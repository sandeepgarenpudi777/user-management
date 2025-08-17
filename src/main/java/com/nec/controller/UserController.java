package com.nec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.nec.entity.User;
import com.nec.service.UserService;

@Controller
public class UserController {

	@Autowired
	private UserService service;
	
	@GetMapping("/")
	public String viewHomePage(Model model) {
		model.addAttribute("users",service.getAll());
		return "index";
	}
	
	@GetMapping("/addUserForm")
	public String addUserForm(Model model) {
		User u=new User();
		model.addAttribute("adduser",u);
		return "add_user";
	}
	
	@PostMapping("/saveUser")
	public String saveUser(@ModelAttribute("user") User user) {
		service.saveUser(user);
		return "redirect:/";
	}
	
	@GetMapping("/showFormForUpdate/{id}")
	public String showFormUpdate(@PathVariable Long id,Model model) {
		User user= service.getUserById(id);
		model.addAttribute("updateuser",user);
		return "update_user";
	}
	
	@GetMapping("/deleteUser/{id}")
	public String deleteUser(@PathVariable Long id) {
		service.deleteById(id);
		return "redirect:/";
	}
}
