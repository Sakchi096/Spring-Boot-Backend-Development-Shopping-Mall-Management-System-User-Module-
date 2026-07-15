package com.tnsif.ShoppingMallManagementUserPgm.Repository;


	
	import org.springframework.data.repository.CrudRepository;

import com.tnsif.ShoppingMallManagementUserPgm.Entity.UserDemo;

	
	//to perform opr on table we use crud repo
	// crud repo contain all the sql queries..it communicate with db
	public interface UserRepo extends CrudRepository<UserDemo, Integer> {

	}




