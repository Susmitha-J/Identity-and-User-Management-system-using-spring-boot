package com.tech.service;

import java.util.List;

import com.tech.entity.User;

public interface UserService {
	
	public String saveOrUpdateUser(User userObj);
	
	public List<User> getAllUsers();
	
	public User getuserById(Integer userId);
	
	public boolean deleteUserById(Integer userId);
	
	public boolean updateUserStatus(Integer userId, String Status);
	
}
