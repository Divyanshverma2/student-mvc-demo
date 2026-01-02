package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.student.entity.User;
import com.student.service.UserService;

@Controller
public class RegisterController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/homePage")
    public String home() {
      
        return "home";
    }
	
	@GetMapping("/registerPage")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
	
	
	@PostMapping("/saveUser")
	public String saveData(@ModelAttribute("user") User user) {
		User sUser=userService.saveUserDetials(user);
		if(sUser.getId()!=null) {
			 return "home";
		}else {
			return "errorPage";
		}
		
		
	}
	
	
	@GetMapping("/showUserPage")
    public String showUser(Model model) {
		List<User> listUser=userService.showUserDetials();
        model.addAttribute("lUser", listUser);
        return "viewUser";
    }
    @GetMapping("/registerPage/id/{id}")
	public User showDataAll(@PathVariable("id")Long id) {
    	 User result= userService.saveuserDetials(id);
		return result;
    	
    }
    @GetMapping("/update/name")
    public String showUpdateForm(Model model) {
        model.addAttribute("user", new User()); 
        return "update"; 
    }

    @PutMapping("/updateData")
    public String updateName(@ModelAttribute("user") User user) {
        userService.updateUser(user);
        return "home";
    }
    
    
    @GetMapping("/updatePage")
    public String updatePage(Model model) {
        model.addAttribute("user", new User());
        return "update";
    }
    
   
    @GetMapping("/deletePage")
    public String deletePage(Model model) {
        model.addAttribute("user", new User());
        return "delete";
    }
   

    @DeleteMapping("/deleteData")
    public String deleteUser(@RequestParam Long id) {
    	
    	userService.deleteUser(id);
     return "home";
    }
   
    }
	
	


