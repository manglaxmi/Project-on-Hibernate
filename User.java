package com.UserManagement.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Users")
public class User {
	
	@Id
	@Column(name="UserId")
	private int userid;
	
	@Column(name="UserName")
	private String username;
	
	@Column(name="UserSalary")
	private int usersalary;
	
	@Column(name="UserAge")
	private int userage;
	
	@Column(name="UserContact")
	private long usercontct;
	
	@Override
	public String toString() {
		return "User [userid=" + userid + ", username=" + username + ", usersalary=" + usersalary + ", userage="
				+ userage + ", usercontct=" + usercontct + "]";
	}

	

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public int getUsersalary() {
		return usersalary;
	}

	public void setUsersalary(int usersalary) {
		this.usersalary = usersalary;
	}

	public int getUserage() {
		return userage;
	}

	public void setUserage(int userage) {
		this.userage = userage;
	}

	public long getUsercontct() {
		return usercontct;
	}

	public void setUsercontct(long usercontct) {
		this.usercontct = usercontct;
	}

}
