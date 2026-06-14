package com.module3;

import java.util.List;
import java.util.Scanner;

import com.module1.Product;
import com.module2.UserInfoImp;

public class Main2 {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("**********Welcome to E-Market**********");
		System.out.println();
		System.out.println("Firstly Register yourself..");
		System.out.println();
		System.out.print("Enter name: ");
		String name=sc.nextLine();
		System.out.print("Enter phone number: ");
		long mob=sc.nextLong();
		sc.nextLine();
		System.out.print("Enter email: ");
		String email=sc.nextLine();
		System.out.print("Enter username: ");
		String username=sc.nextLine();
		
		System.out.print("Enter password: ");
		String password=sc.nextLine().trim();
		
		System.out.print("Re-enter password: ");
		String pass=sc.nextLine().trim();
		
		if(password.equals(pass)) 
		{
			System.out.println();
			System.out.println("Registration done sucessfully......!!!");
			Product p1 = new Product();
			p1.setName(name);
			p1.setMob(mob);
			p1.setEmail(email);
			p1.setUsername(username);
			p1.setPassword(password);
		
			UserInfoImp u1 = new UserInfoImp();
			u1.showDetails(p1);
			
			System.out.println();
			
			System.out.println("Enter number for login or logout...");
			System.out.println("1. Login"+"        2.Logout");
			int num=sc.nextInt();
			
			List<Product> products = null;
			switch(num) {
				
			case 1:
				 products=u1.login(p1);
				if (products != null) {
				    u1.cart(products);
				}
				break;
				
			case 2:
				u1.logout();
				break;
				
			default:
				System.out.println("Invalid input..");
			}
		}
		else {
			System.out.println("Wrong password...");
			
		}
	}
}
