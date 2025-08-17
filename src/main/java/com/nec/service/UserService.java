package com.nec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nec.entity.User;
import com.nec.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository repository;
	
	public List<User> getAll(){
		return repository.findAll();
	}
	
	public User getUserById(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	public void saveUser(User user) {
		repository.save(user);
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
}
