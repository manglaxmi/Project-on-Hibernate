package com.UserManagement.Controller;

import java.util.Scanner;

import com.UserManagement.Service.UserService;
import com.UserManagement.ServiceIMPL.UserIMPL;

public class MainController {

	public static void main(String[] args) {
		UserService user = new UserIMPL();
		Scanner sc = new Scanner(System.in);
		boolean flag=true;
		System.out.println("*****************************************");
		System.out.println("                 WELL COME               ");
		System.out.println("*****************************************");

while(flag) {
		
		System.out.println("-----------------------------------------");
		System.out.println("-----------------------------------------");
		System.out.println(" 1: Add User                             ");
		System.out.println(" 2: Show User                            ");
		System.out.println(" 3: Update User                          ");
		System.out.println(" 4: Delete User                          ");
		System.out.println(" 5: Exit User                            ");
		System.out.println("-----------------------------------------");
		System.out.println("-----------------------------------------");
		System.out.println("Enter your choice Between 1 to 5         ");

		int ch = sc.nextInt();
		
		switch(ch) {
		case 1:user.addUser();
		break;
		
		case 2: user.displayUser();
		break;
		
		case 3: user.updateUser();
		break;
		
		case 4: user.deleteUser();
		break;
		
		case 5: user.exitUser();
		break;
		
		case 6: flag =false;
		break;
		
		default : System.out.println("Invalid Choice ,Please Re- Enter Valid Choice");
		}

	}
sc.close();

	}
}
