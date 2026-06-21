package com.jsp.databaseproject.springbootcrud_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.jsp.databaseproject.springbootcrud_app.dto.User;

public interface UserRepository extends JpaRepository<User, Integer>{

//	Custom method for findById
//	public User findById(int uid);
	
//	@Query("select u from User u where u.email=?1 and password=?2")
//	public User login(String email,String password);
	
	@Query("select u from User u where u.email=?1")
	public User login(String email);
}
