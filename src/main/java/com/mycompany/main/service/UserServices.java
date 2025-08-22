package com.mycompany.main.service;

import com.mycompany.main.entity.User;

public interface UserServices {
	public boolean registerUser(User user);
	public User loginUser(String email, String password);
}
