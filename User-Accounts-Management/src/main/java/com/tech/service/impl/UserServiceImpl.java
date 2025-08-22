package com.tech.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tech.entity.User;
import com.tech.repository.UserRepository;
import com.tech.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepo;

	@Override
	public String saveOrUpdateUser(User userObj) {
		
		try {
			
			Integer userId = userObj.getUserId();
			
			if(userId==null) {
				userObj.setActiveSwitch("Y");
			}
			
			userRepo.save(userObj);
			
			if(userId!=null) {
				return "User updated in Service Layer";
			}
			else {
				return "User created in Service Layer";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Error might be!!";
	}

	@Override
	public List<User> getAllUsers() {
		return userRepo.findAll();
	}

	@Override
	public User getuserById(Integer userId) {
		
		Optional<User> userFoundById = userRepo.findById(userId);
		
		if(userFoundById.isPresent()) {
			return userFoundById.get();
		}
		
		return null;
	}

	@Override
	public boolean deleteUserById(Integer userId) {
		
		boolean existsById = userRepo.existsById(userId);

		if(existsById) {
			userRepo.deleteById(userId);
			return true;
		}
		return false;
	}

	@Override
	public boolean updateUserStatus(Integer userId, String Status) {
		try {
			userRepo.updateUserAccStatus(userId, Status);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}


}
