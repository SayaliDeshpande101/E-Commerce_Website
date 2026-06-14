package com.module2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import com.module1.Product;

public class UserInfoImp implements UserInfoInt {
	Scanner sc = new Scanner(System.in);

	@Override
	public void showDetails(Product p1) 
	{
		System.out.println();
		System.out.println("Profile created successfully...");
		System.out.println();
		System.out.println("Name: " + p1.getName());
		System.out.println("Mobile Number: " + p1.getMob());
		System.out.println("Email: " + p1.getEmail());
		System.out.println("Username: " + p1.getUsername());

	}

	@Override
	public List<Product> login(Product p11) {
		List<Product> p = new ArrayList<Product>();

		while (true) {
			System.out.print("Loging with username: ");
			String us = sc.nextLine();
			System.out.println("Enter password: ");
			String ps = sc.nextLine();

			if (us.equals(p11.getUsername()) && ps.equals(p11.getPassword())) {
				Product p1 = new Product(1, "Smart Watch", 2000f, 4.0f);
				Product p2 = new Product(2, "Smart TV", 20000f, 4.5f);
				Product p3 = new Product(3, "Bluetooth speaker", 5000f, 4.2f);
				Product p4 = new Product(4, "Laptop", 60000f, 4.0f);
				Product p5 = new Product(5, "OnePlus Mobile", 35000f, 4.5f);

				p.add(p1);
				p.add(p2);
				p.add(p3);
				p.add(p4);
				p.add(p5);
				System.out.println("List of the products:- ");
				System.out.println();
				for (Product ps1 : p) {
					System.out.println(ps1);
				}
				System.out.println();

				System.out.println("Filter by using:    1.ID" + "      2.Ratings");
				int n = sc.nextInt();
				sc.nextLine();

				Comparator<Product> comparator = null;

				switch (n) {

				case 1:
					comparator = (o1, o2) -> Integer.compare(o1.getPid(), o2.getPid());

					break;
				case 2:
					comparator = (o1, o2) -> Float.compare( o2.getRating(), o1.getRating());

					break;
				default:
					System.out.println("Invalid option. Sorting by ID by default.");
					comparator = (o1, o2) -> Integer.compare(o1.getPid(), o2.getPid());
				}

				Collections.sort(p, comparator);

				System.out.println("Products after sorting");
				System.out.println();
				for (Product ps2 : p) {
					System.out.println(ps2);
				}
				

				return p;
			} 
			else
			{
				System.out.println("Login failed....Please check username and password..!!");
			}

		}
	}

	public void cart(List<Product> products) {

		List<Product> cart = new ArrayList<Product>();
		while (true) {
			System.out.println();
			System.out.println("Do you want to: ");
			System.out.println("1.Add product " + "      2.Remove product " + "       3.View cart " + "      4.Logout");

			int ch = sc.nextInt();
			switch (ch) {

			case 1:
				System.out.println("Enter the product ID to add: ");
				int a = sc.nextInt();

				boolean add = false;
				for (Product prod : products) {
					if (prod.getPid() == a) {
						cart.add(prod);
						add = true;
						System.out.println("Product added sucessfully...!!");
						System.out.println();
						break;
					}
				}

				if (!add) {
					System.out.println("Product Id not found");
				}
				break;

			case 2:
				
				System.out.println("Enter the product ID to remove the product: ");
				int r = sc.nextInt();

				boolean found = false;

				for (int i = 0; i < cart.size(); i++) {
					Product prod1 = cart.get(i);
					if (prod1.getPid() == r) {
						cart.remove(i);
						found = true;
					}
				}

				if (found == true) {
					System.out.println("Product removed successfully...");
					System.out.println();
				} else {
					System.out.println("Product not found in the cart");
					System.out.println();
				}
				
				break;

			case 3:
				System.out.println("Your cart: ");
				if (cart.isEmpty()) {
					System.out.println("Your cart is empty...!!");
				} else {
					for (Product pd : cart) {
						System.out.println(pd);
					}
				}
				break;

			case 4:
				float total=0;
				for(Product c1:cart) {
					System.out.println(c1);
				}
				System.out.println();
				
				for(Product c:cart) {
					total+=c.getPrice();
					
				}
				System.out.println("Total amount: "+total);
				System.out.println();
				System.out.println("Logging out..!!");
				System.out.println("Thanks for visiting...!!" + "Visit again...!!");
				return;

			default:
				System.out.println("Invalid option..");
			}
		}

	}

	@Override
	public void logout() {
		System.out.println("Logging out..!!");
		System.out.println("Thanks for visiting...!!" + "Visit again...!!");

	}

}
