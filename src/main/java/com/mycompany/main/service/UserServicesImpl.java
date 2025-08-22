package com.mycompany.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mycompany.main.entity.User;
import com.mycompany.main.repo.UserRepository;

@Service
public class UserServicesImpl implements UserServices {
	
	@Autowired
	private UserRepository userRepo;

	@Override
	public boolean registerUser(User user) {
		
		boolean status = false;
		try {
			userRepo.save(user);
			status = true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public User loginUser(String email,String password) {
		User user = new User();
		try {
			user = userRepo.findByEmail(email);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return user;
	}

}
