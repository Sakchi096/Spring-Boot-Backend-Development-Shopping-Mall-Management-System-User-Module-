package com.tnsif.ShoppingMallManagementUserPgm.Controller;
	import java.util.List;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Controller;
	import org.springframework.web.bind.annotation.DeleteMapping;
	import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
	import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RestController;

import com.tnsif.ShoppingMallManagementUserPgm.Entity.UserDemo;
import com.tnsif.ShoppingMallManagementUserPgm.Service.UserService;

	

	//@Controller
	
	//connect postman
@RestController
	public class UserController {
	@Autowired
	private UserService us;

	@PostMapping("/saveUser") // to save the data
	public UserDemo registerUser(@RequestBody UserDemo u ) {
		return us.registerUser(u);
	}
	@GetMapping("/getUser")
	public List<UserDemo> getUser(){
		return us.getUser();
	}
	@DeleteMapping("/deleteUser/{id}")
	public void deleteshop(@PathVariable ("id")Integer id) {
		us.DeleteUser(id);
	}
	
	
	@PutMapping("/updateUser/{id}")
    public UserDemo UpdateUser(@PathVariable("id") Integer id, @RequestBody UserDemo u) {
        return us.UpdateFullUser(id, u);
    }
	
	@PatchMapping("/patchUser/{id}")
	public UserDemo patchUser(@PathVariable("id") Integer id, @RequestBody UserDemo u) {
	    return us.UpdatePartialUser(id, u);
	}
	}

	


