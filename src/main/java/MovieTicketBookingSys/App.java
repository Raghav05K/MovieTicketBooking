package MovieTicketBookingSys;

import java.util.Scanner;

import movie.crud.CRUD;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
      CRUD cr=new CRUD();
      
      Scanner sc=new Scanner(System.in);
      
      System.out.println("Enter 1 to Book a Ticket :");
      System.out.println("Enter 2 views Bookings :");
      System.out.println("Enter 3 Update Number of Seats :");
      System.out.println("Enter 4 Cancel Booking by Customer Name :");
      
      int i=sc.nextInt();
      
      switch (i) {
	case 1:{
		cr.add();
		break;
	}
	case 2:{
		cr.getAllBookings();
		break;
	}
	case 3:{
		cr.update();
		break;
	}
	case 4:{
		cr.delete();
		break;
	}
		
	}
    }
}
