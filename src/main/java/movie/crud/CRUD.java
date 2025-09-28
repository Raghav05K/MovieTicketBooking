package movie.crud;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import movie.entity.MovieTicket;
import movie.utility.Movie_Utility;

public class CRUD {
	
	public void add() {
		MovieTicket mt=new MovieTicket();
		
		
		SessionFactory factory=Movie_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Movie Name :");
		String m=sc.nextLine();
		mt.setMovieName(m);
		
		System.out.println("Enter Customer Name :");
		String c=sc.nextLine();
		mt.setCustName(c);
		
		System.out.println("Enter Show Time :");
		String t=sc.nextLine();
		mt.setShowTime(t);
		
		System.out.println("Enter Number of Seat :");
		int n=sc.nextInt();
		mt.setSeatsBooked(n);
		
		session.persist(mt);
		transaction.commit();
		session.close();
	}
	
	public void getAllBookings() {
		SessionFactory factory=Movie_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		List<MovieTicket> list=session.createQuery("select a from MovieTicket a",MovieTicket.class).getResultList();
		list.stream().forEach(k->System.out.println(k));
		
		transaction.commit();
		session.close();
	
	}
	
	public void update() {
		
		MovieTicket mt=new MovieTicket();
		
		SessionFactory factory=Movie_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter ID to Update Seats :");
		int i=sc.nextInt();
		
		MovieTicket t=session.find(MovieTicket.class, i);
		System.out.println("Enter Number of Tickets to Update :");
		int ii=sc.nextInt();
	    t.setSeatsBooked(ii);
		
		session.persist(t);
		transaction.commit();
		session.close();
		
	}
	
	public void delete() {
		
        MovieTicket mt=new MovieTicket();
		
		SessionFactory factory=Movie_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name of Customer to Delete Booking :");
		String c=sc.nextLine();
		
		MovieTicket m=session.find(MovieTicket.class, c);
		
		session.remove(m);
		
		transaction.commit();
		session.close();
		
		
	}

}
