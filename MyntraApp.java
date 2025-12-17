package com.Myntra;
import java.util.Scanner;
public class MyntraApp {
public static void main(String[]args) {
	Product []products=new Product[5];
	Product shirt=new Product("Formal Shirt","SH123Q4WF",499.99);
	Product tShirt=new Product("Full T-Shirt","TSH523Q4WF",299.99);
	Product shoes=new Product("Casual Shoes","SHO502lQWF",499.99);
	Product trouser=new Product("Trouser","SH123Q4WF",799.99);
	Product jacket=new Product("Jacket","SH123Q4WF",999.99);
	products[0]=shirt;
	products[1]=tShirt;
	products[2]=shoes;
	products[3]=trouser;
	products[4]=jacket;
	Scanner sc=new Scanner(System.in);
	System.out.println("====== Welcome to Myntra ======");
	System.out.println("Choose your option :");
	System.out.println("1. Login ");
	System.out.println("2. Exit ");
	int option=sc.nextInt();
	if(option==2) {
		System.out.println("Log out Succesfully!");
		System.exit(0);
	}
	sc.nextLine();
	System.out.println("Enter UserName :");
	String userName=sc.nextLine();
	System.out.println("Enter UserID :");
	String userId=sc.nextLine();
	System.out.println("Type Your Password :");
	String password=sc.nextLine();
	Login login=new Login(userName,userId,password);
	System.out.println("=== Search Your product ====");
	System.out.println("Type Your Product Name :");
	String productName=sc.nextLine();
	SearchProduct.searchProduct(products, productName);
	sc.close();
}
}

