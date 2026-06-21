package com.jsp.databaseproject.springbootcrud_app.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.databaseproject.springbootcrud_app.dto.User;
import com.jsp.databaseproject.springbootcrud_app.repository.UserRepository;

@Repository
public class UserDao {

	@Autowired
	private UserRepository repository;
	
	//save
	public void saveUser(User user)
	{
		repository.save(user);
	}
	
//	public User findUserById(int uid)
//	{
//		return repository.findById(uid);
//	}
	
	
	//By using optional Class findUserById
//	public Optional<User> findUserById(int uid)
//	{
//		return repository.findById(uid);
//	}
	
	//findbyid
	public User findUserById(int uid)
	{
		Optional<User> dbUser=repository.findById(uid);
		if(dbUser.isPresent())
		{
			return dbUser.get();
		}
		else
		{
			return null; //throw CE
		}
	}
	
	//update
	public User updateUser(User user)
	{
		return repository.save(user);
	}
	
	//login
//	public User login(User user)
//	{
//		return repository.login(user.getEmail(), user.getPassword());
//	}
	  
	public User login(User user)
	{
		return repository.login(user.getEmail());
	}
	
	
	//delete
	public void deleteUser(int uid)
	{
		repository.deleteById(uid);
	}

	
	//findAll
	public List<User> findAllUser()
	{
		return repository.findAll();
	}
}
