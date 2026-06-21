package com.jsp.databaseproject.springbootcrud_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.databaseproject.springbootcrud_app.dto.User;
import com.jsp.databaseproject.springbootcrud_app.service.UserService;

@RestController
//@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService service;
	
	@PostMapping("/user/save")
	public void saveUser(@RequestBody User user)
	{
		service.saveUser(user);
	}
	
//	@GetMapping("/user/find/id")
//	public User findUserById(@RequestParam int uid)
//	{
//		return service.findUserById(uid);
//	}
	
	 //by using optional class findUserById
//	@GetMapping("/user/find/{uid}")
//	public Optional<User> findUserById(@PathVariable int uid)
//	{
//		return service.findUserById(uid);
//	}
	
	@GetMapping("/user/find/{uid}")
	public User findUserById(@PathVariable int uid)
	{
		return service.findUserById(uid);
	}
	
	//update
	@PutMapping("/user/update")
	public User updateUser(@RequestBody User user)
	{
		return service.updateUser(user);
	}
	
	//login
//	@PostMapping("/user/login")
//	public User login(@RequestBody User user)
//	{
//		return service.login(user);
//	}
	
	//login
	@PostMapping("/user/login")
	public User login(@RequestBody User user)
	{
		return service.login(user);
	}
	
	
	//delete
	@DeleteMapping("/user/delete/id")
	public String deleteUser(@RequestParam int uid)
	{
		return service.deleteUser(uid);
	}
	
	
	//findall
	@GetMapping("/user/findall")
	public List<User> findAllUser()
	{
		return service.findAllUser();
	}
	
	
	
}
