package com.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.User;
import com.student.repo.UserRepo;
@Service
public class UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	public User saveUserDetials(User user) {
		User sUser=userRepo.save(user);
		return sUser;
		
	}
	
	
	public List<User> showUserDetials() {
		List<User> lUser=userRepo.findAll();
		return lUser;
		
	}


	public User saveuserDetials(Long id) {
		User vUser=userRepo.findAllById(id);
		return vUser;
	}


	public User updateUser(User user) {
		User nUser=userRepo.save(user);
		return nUser;
	}
		public User deleteUser(Long id) {
			userRepo.deleteById(id);
		return null ;
	}
}


