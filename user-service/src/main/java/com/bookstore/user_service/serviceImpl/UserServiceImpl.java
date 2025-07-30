package com.bookstore.user_service.serviceImpl;

import java.util.List;

import com.bookstore.user_service.entities.User;
import com.bookstore.user_service.userservice.UserService;


import com.bookstore.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

	
	@Autowired
	private UserRepository userRepository;
	
	 
	@Override
	public User createUser(User user) {
		return userRepository.save(user);
	}

	
	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		List<User> userlist = userRepository.findAll();
		return userlist;
	}

	@Override
	public User getUserById(Long userId) {
		
		return null;
	}

	@Override
	public User updateUser(User user, Long userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUser(Long userId) {
		// TODO Auto-generated method stub
		
	}

}
