package com.jsp.databaseproject.springbootcrud_app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.databaseproject.springbootcrud_app.dao.UserDao;
import com.jsp.databaseproject.springbootcrud_app.dto.User;
import com.jsp.databaseproject.springbootcrud_app.exception.InvalidId;

@Service
public class UserService {

	@Autowired
	private UserDao dao;
	
	public void saveUser(User user)
	{
		dao.saveUser(user);
	}

	//custom findUserById method
//	public User findUserById(int uid)
//	{
//		User dbUser= dao.findUserById(uid);
//		if(dbUser != null)
//		{
//			return dbUser;
//		}
//		else
//		{
//			return null; // throw custom exception
//		}
//	}
	
	//by using optional class findUserById
//	public Optional<User> findUserById(int uid)
//	{
//		return dao.findUserById(uid);
//	}
	
	public User findUserById(int uid)
	{
		User dbUser=dao.findUserById(uid);
		if(dbUser != null)
		{
			return dbUser;
		}
		else
		{
			  throw new InvalidId();
		}
	}
	
	//update 
	public User updateUser(User user)
	{
		User dbUser = dao.findUserById(user.getUid());
		if(dbUser != null)
		{
			return dao.updateUser(user);
		}
		else
		{
			return null;
		}
	}
	
	//login
//	public User login(User user)
//	{
//		User dbUser=dao.login(user);
//		if(dbUser != null)
//		{
//			return dbUser;
//		}
//		else
//		{
//			return null;
//		}
//	}
	
	//login
	public User login(User user)
	{
		User dbUser=dao.login(user);
		if(dbUser != null)
		{
			if(dbUser.getPassword().equals(user.getPassword()))
			{
				return dbUser;
			}
			else
			{
				return null;
			}
		}
		else
		{
			return null;
		}
	}
	
	
	//delete
	public String deleteUser(int uid)
	{
		User dbuser=dao.findUserById(uid);
		if(dbuser!=null)
		{
			dao.deleteUser(uid);
			return "deleted successfully";
		}
		else
		{
			throw new InvalidId();
		}
	}
	
	
	//findall
	public List<User> findAllUser()
	{
		return dao.findAllUser();
	}
	
	
	
}
