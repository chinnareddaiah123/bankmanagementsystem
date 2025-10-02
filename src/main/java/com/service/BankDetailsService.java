package com.service;

import java.util.Scanner;

public class BankDetailsService {
	Scanner s=new Scanner(System.in);
	public void customerRegistration()
	{
		System.out.println("Enter the customer mobile number");
		long mobilenumber=s.nextLong();
		System.out.println("Enter the customer password");
		String password=s.next();
	}

}
