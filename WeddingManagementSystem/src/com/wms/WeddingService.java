package com.wms;

import java.util.LinkedHashMap;


public class WeddingService {
	LinkedHashMap<Integer, CreateAccount> accounts;
	LinkedHashMap<Integer, String> proposel;
	
	
	
	public WeddingService() {
		accounts = new LinkedHashMap<>();
		proposel = new LinkedHashMap<>();
	}
	
	public void createAccount(int acc_Id, String acc_name, long ph_num, String date, int salary, double height) {
		if (accounts.containsKey(acc_Id)) {
			System.out.println("Account ID already exist");
		}else {
			
			CreateAccount caobj = new CreateAccount(acc_Id,acc_name, ph_num, date, salary, height);
			accounts.put(acc_Id, caobj);
		}
	}
	
	
	public void updateAccount(int acc_Id, String acc_name, long ph_num, String date, int salary, double height) {
		
		if (accounts.containsKey(acc_Id)) {
			
			accounts.remove(acc_Id);
			CreateAccount caobj = new CreateAccount(acc_Id,acc_name, ph_num, date, salary, height);
			accounts.put(acc_Id, caobj);
			
		}else {
			System.out.println("Account Not exist");
		}
		
	}
	
	public void deleteAccounts(int acc_Id) {
	if (accounts.containsKey(acc_Id)) {
				
				accounts.remove(acc_Id);
				
			}else {
				System.out.println("Account Not exist");
			}
		}
	
	public void viewAccounts() {
		// TODO Auto-generated method stub
		for(CreateAccount account : accounts.values()) {
			System.out.println(account);
		}
	}
	
	public void viewSelect(int acc_Id, int pro_Id) {
		if(proposel.containsKey(pro_Id)) {
			String str = Integer.toString(acc_Id);
			String pro = proposel.get(pro_Id) + " "+str;
			proposel.put(pro_Id, pro);
		}
		else {
			if(accounts.containsKey(pro_Id)) {
				String str = Integer.toString(acc_Id);
				proposel.put(pro_Id, str);
			}
			else {
				System.out.println("Proposels ID doesn't Exist");
			}
		}
	}
	
	public void viewProp(int acc_Id) {
		System.out.println("Proposel ID's for you \n"+proposel.get(acc_Id));
	}
	
	
	
}
