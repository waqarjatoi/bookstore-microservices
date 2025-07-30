package com.bookstore.user_service.userservice;
import java.util.List;

import com.bookstore.user_service.entities.User;

public interface UserService {

	User createUser(User user);
	
	List<User> getAllUsers();
	
	User getUserById(Long userId);
	
	User updateUser(User user, Long userId);
	
    void deleteUser(Long userId);
	
	
	
}
