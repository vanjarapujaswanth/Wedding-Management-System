package com.wms;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		WeddingService service = new WeddingService();
		
		while(true) {
			System.out.println();
			System.out.println("*******************************");
			System.out.println("*******************************");
			System.out.println("Wlcome to Wedding management system ");
			System.out.println("1.Create Account");
			System.out.println("2.Update Data");
			System.out.println("3.Delete Data");
			System.out.println("4.View All Accounts");
			System.out.println("5.View Proposels");
			System.out.println("6. Select Proposel");
			System.out.println("7.Exit");
			System.out.println("*******************************");
			System.out.println("*******************************");
			int choice = sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter account ID: ");
				int acc_Id = sc.nextInt();
				System.out.println("Enter Name: ");
				String acc_name = sc.next();
				System.out.println("Enter Phone Number: ");
				long ph_num = sc.nextLong();
				System.out.println("Enter Data of Birth: ");
				String date = sc.next();
				System.out.println("Enter Salary: ");
				int salary = sc.nextInt();
				System.out.println("Enter Height: ");
				int height = sc.nextInt();
				service.createAccount(acc_Id, acc_name, ph_num, date, salary, height);
				break;
			case 2:
				System.out.println("-------Please Updated Details------");
				System.out.println("Enter account ID: ");
				int acc_Id1 = sc.nextInt();
				System.out.println("Enter Name: ");
				String acc_name1 = sc.next();
				System.out.println("Enter Phone Number: ");
				long ph_num1 = sc.nextLong();
				System.out.println("Enter Data of Birth: ");
				String date1 = sc.next();
				System.out.println("Enter Salary: ");
				int salary1 = sc.nextInt();
				System.out.println("Enter Height: ");
				double height1 = sc.nextDouble();
				service.updateAccount(acc_Id1, acc_name1, ph_num1, date1, salary1, height1);
				break;
				
			case 3:
				System.out.println("Enter account ID: ");
				int acc_Id2 = sc.nextInt();
				service.deleteAccounts(acc_Id2);
				break;
			case 4:
				service.viewAccounts();
				break;
			case 5:
				System.out.println("Enter your ID: ");
				acc_Id2 = sc.nextInt();
				service.viewProp(acc_Id2);
				break;
			case 6:
				service.viewAccounts();
				System.out.println("Enter your Id: ");
				acc_Id = sc.nextInt();
				System.out.println("Enter Proposel Id: ");
				int pro_Id = sc.nextInt();
				service.viewSelect(acc_Id, pro_Id);
				break;
			case 7:
				return;
				
			}
			
		}

		

	}

}
