package com.apurva.programs;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.apurva.entities.Account;

import jakarta.persistence.Query;

public class DeleteAccount {
public static void main (String[]args) {
	
	Configuration cfg = new Configuration().configure();
	SessionFactory sf = cfg.addAnnotatedClass(Account.class).buildSessionFactory();
	Session ses = sf.getCurrentSession();
	ses.beginTransaction();

	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Number to Delete:");
	int no = sc.nextInt();

	Query q = ses.createQuery("delete from Account where accno = :no");
	q.setParameter("no", no);
	int rows = q.executeUpdate();

	if (rows > 0) {
	    System.out.println("Account deleted successfully");
	} else {
	    System.out.println("Account not found");
	}

	ses.getTransaction().commit();
	ses.close();
	sf.close();
}
}