package com.apurva.programs;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.apurva.entities.Account;

public class NewAccount {
	public static void main (String[] args) {
		
		Scanner sc=new Scanner (System.in);
		String accnm, acctype;
		int accno;
		float balance;
		System.out.println("Enter Account Number:");
		accno=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Account Holder Nmae:");
		accnm=sc.nextLine();
		System.out.println("Enter Account Type:");
		acctype=sc.nextLine();
		System.out.println("Enter Account Balance:");
		balance=sc.nextFloat();
		
		Account obj= new Account();
		obj.setAccno(accno);
		obj.setAccnm(accnm);
		obj.setAcctype(acctype);
		obj.setBalance(balance);
		
		Configuration cfg= new Configuration().configure();
		SessionFactory sf= cfg.addAnnotatedClass(Account.class).buildSessionFactory();
		Session ses=sf.getCurrentSession();
		ses.beginTransaction();
		
		ses.persist(obj);
		ses.getTransaction().commit();
		System.out.println("New Account Created");
	}

}
