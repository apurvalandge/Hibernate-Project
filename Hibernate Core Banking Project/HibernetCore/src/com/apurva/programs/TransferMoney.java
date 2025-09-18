package com.apurva.programs;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.apurva.entities.Account;

public class TransferMoney {
	public static void main (String[] args) {
		Configuration cfg= new Configuration().configure();
		SessionFactory sf= cfg.addAnnotatedClass(Account.class).buildSessionFactory();
		Session ses=sf.getCurrentSession();
		ses.beginTransaction();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Sender Account Number");
	int senderno = sc.nextInt();

	System.out.println("Enter Reciver Account Number");
	int receiverno = sc.nextInt();

	System.out.println("Enter Amount to Transfer");
	float amt = sc.nextFloat();
	
	Account Senacc= ses.get(Account.class, senderno);
	Account Receacc= ses.get(Account.class, receiverno);
	
	if(Senacc!= null && Receacc!= null) {
		if(Senacc.getBalance()>=amt) {
			Senacc.setBalance(Senacc.getBalance()-amt);
			Receacc.setBalance(Receacc.getBalance()+amt);
			ses.update(Senacc);
			ses.update(Receacc);
			System.out.println("Transfer Successful");
			System.out.println("Balance of Sender Account: "+Senacc.getBalance());
			System.out.println("Balance of Receiver  Account: "+Receacc.getBalance());	
		}
	
		else {
			System.out.println("Insufficient Balance");
		}
	}else {
		System.out.println("Both Accounts Not Found");
	}
	ses.getTransaction().commit();
}
}