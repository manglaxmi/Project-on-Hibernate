package com.UserManagement.ServiceIMPL;

import java.io.Serializable;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.UserManagement.Hibernate.HibernateConnection;
import com.UserManagement.Model.User;
import com.UserManagement.Service.UserService;

public class UserIMPL implements UserService {
	User us = new User();

	@Override
	public void addUser() {
		Scanner sc = new Scanner(System.in);
		System.out.println("How Many Users You Want To Add:- ");
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			System.out.println("Enter the UserId:- ");
			us.setUserid(sc.nextInt());
			System.out.println("Enter the User Nane:- ");
			us.setUsername(sc.next());
			System.out.println("Enter the User Salary:- ");
			us.setUsersalary(sc.nextInt());
			System.out.println("Enter the User Age:- ");
			us.setUserage(sc.nextInt());
			System.out.println("Enter the User Contact:- ");
			us.setUsercontct(sc.nextLong());

			SessionFactory sf = HibernateConnection.getSessionFactory();
			Session s = sf.openSession();
			Serializable ids = s.save(us);

			s.beginTransaction().commit();
			System.out.println(ids + "User Added");
		}

	}

	@Override
	public void displayUser() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the User id:- ");
		int id = sc.nextInt();
		SessionFactory sf = HibernateConnection.getSessionFactory();
		Session s = sf.openSession();

		User use = s.get(User.class, id);

		if (use != null) {
			System.out.println(use);
		} else {
			System.out.println("Wrong Id");
		}
	}

	@Override
	public void updateUser() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the User id:- ");
		int id = sc.nextInt();
		SessionFactory sf = HibernateConnection.getSessionFactory();
		Session s = sf.openSession();

		User use = s.get(User.class, id);
		if (use != null) {
			System.out.println("Enter the new Name:- ");
			use.setUsername(sc.next());

			System.out.println("Enter the New Contact:- ");
			use.setUsercontct(sc.nextLong());
			s.update(use);
			System.out.println("UPDATE USER");
			s.beginTransaction().commit();

		} else {
			System.out.println("WRONG ID");
		}

	}

	@Override
	public void deleteUser() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the User id:- ");
		int id=sc.nextInt();
		SessionFactory sf=HibernateConnection.getSessionFactory();
		Session s=sf.openSession();
		
	us=s.get(User.class, id);
		if(us!=null) {
			System.out.println(us);
			s.delete(us);
		System.out.println("DELETED");
		
		
	} else {
		System.out.println("WRONG ID");
	}
		s.beginTransaction().commit();
	}
	
	@Override
	public void exitUser() {
		System.out.println("**************************************");
		System.out.println("             THANK YOU                ");
		System.out.println("**************************************");
	}

}
