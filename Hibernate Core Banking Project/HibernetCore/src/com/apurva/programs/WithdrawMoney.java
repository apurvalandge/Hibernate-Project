package com.apurva.programs;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.apurva.entities.Account;

public class WithdrawMoney {
	public static void main (String[] args) {
		Configuration cfg= new Configuration().configure();
		SessionFactory sf= cfg.addAnnotatedClass(Account.class).buildSessionFactory();
		Session ses=sf.getCurrentSession();
		ses.beginTransaction();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Account Number");
	int no = sc.nextInt();
	
	Account acc= ses.get(Account.class, no);
	if(acc!=null) {
		System.out.println("Enter amount to withdraw:");
		float amt=sc.nextFloat();
		
		if(acc.getBalance()>=amt) {
			acc.setBalance(acc.getBalance()-amt);
			
			ses.update(acc);
			System.out.println("Withdrawl successful! Remaining Balance= "+acc.getBalance());
			}
		else {
			System.out.println("Insufficient Balance! Current Balance= "+acc.getBalance());
		}
	}
		else {
			System.out.println("Account not found!");
		}
		ses.getTransaction().commit();
		
	}
	}


