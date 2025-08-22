package com.tech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.tech.entity.User;
import com.tech.service.UserService;

@Controller
public class UserController {
	
	@Autowired
	private UserService userServiceObj;
	
	@GetMapping("/users")
	public String getAllUser(Model m) {
		m.addAttribute("usersAttr", userServiceObj.getAllUsers());
		return "index";
	}
	
	@GetMapping("user/new")
	public String createUserForm(Model m) {
		
		User userObj = new User();
		m.addAttribute("userAttr", userObj);
		
		return "createUser";
	}
	
	@PostMapping("users")
	public String saveUser(@ModelAttribute("userAttr") User newUserObj) {
		userServiceObj.saveOrUpdateUser(newUserObj);
		return "redirect:/users";
	}
	
	@GetMapping("user/edit/{id}")
	public String updateUserForm(@PathVariable Integer id, Model m) {
		m.addAttribute("editUserAttr", userServiceObj.getuserById(id));
		return "editUser";
	}
	
	@PostMapping("/user/{id}")
	public String updateUser(@PathVariable Integer id, @ModelAttribute("editUserAttr") User editUserObj) {
		
		userServiceObj.saveOrUpdateUser(editUserObj);
		
		return "redirect:/users";
	}
	
	@GetMapping("/user/{id}")
	public String deleteStudent(@PathVariable Integer id, Model model) {
		userServiceObj.deleteUserById(id);
		model.addAttribute("msg", "Deleted!!!");
		return "forward:/users";
	}
	
	@GetMapping("/user/updateStatus/{id}/{status}")
	public String updateStatus(@PathVariable Integer id, @PathVariable String status, Model m) {
//		User u = userServiceObj.getuserById(id);
//		String newStatus = "";
		if(status.equals("Y")) {
			m.addAttribute("msg", "Activated");
		}
		else {
			m.addAttribute("msg", "De-Activated");
		}
		userServiceObj.updateUserStatus(id, status);
		return "forward:/users";
	}

}
