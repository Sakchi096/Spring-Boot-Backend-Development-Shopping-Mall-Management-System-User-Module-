package com.tnsif.ShoppingMallManagementUserPgm.Entity;

	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.Id;
	import jakarta.persistence.Table;

	// demo for entity package

	@Entity
	@Table(name="UserTable")
	public class UserDemo {
		@Id // make id as primary key
		@GeneratedValue // auto genrate of PK
		private int id;
		private String name;
		private String emails;
		private String designation;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmails() {
			return emails;
		}
		public void setEmails(String emails) {
			this.emails = emails;
		}
		public String getDesignation() {
			return designation ;
		}
		public void setDesignation(String designation) {
			this.designation = designation;
		}
		
	}


