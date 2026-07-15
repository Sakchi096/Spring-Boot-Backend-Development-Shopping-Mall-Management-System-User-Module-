package com.tnsif.ShoppingMallManagementUserPgm.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.ShoppingMallManagementUserPgm.Entity.UserDemo;
import com.tnsif.ShoppingMallManagementUserPgm.Repository.UserRepo;
	@Service // too tell this class is a service clss
	public class UserService {
	@Autowired
	private UserRepo ur;

	// create
	public UserDemo registerUser(UserDemo u) {
		return ur.save(u);
	}

	//read
	public List<UserDemo> getUser(){
		return(List<UserDemo>)ur.findAll();
		
	}

	//delete
	public void DeleteUser(Integer id) {
		ur.deleteById(id);
	}
	
	//update (by id) full update
	public UserDemo UpdateFullUser(Integer id, UserDemo u) {
        return ur.findById(id).map(existingUser -> {
            // Overwrite all data fields completely
            existingUser.setName(u.getName());
            existingUser.setEmails(u.getEmails());
            existingUser.setDesignation(u.getDesignation());
            return ur.save(existingUser);
        }).orElse(null); // Returns null if the user doesn't exist
    }
	
	// patch (PATCH - Partial Update)
	public UserDemo UpdatePartialUser(Integer id, UserDemo u) {
	    return ur.findById(id).map(existingUser -> {
	        // Only update the field if it is provided in the JSON body
	        if (u.getName() != null) {
	            existingUser.setName(u.getName());
	        }
	        if (u.getEmails() != null) {
	            existingUser.setEmails(u.getEmails());
	        }
	        if (u.getDesignation() != null) {
	            existingUser.setDesignation(u.getDesignation());
	        }
	        return ur.save(existingUser);
	    }).orElse(null);
	}
    


	
	}



