package movie.utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Movie_Utility {
	
	private Movie_Utility() {}
	
	public static SessionFactory factory;
	
	public static SessionFactory getSessionFactory() {
		if(factory==null) {
			factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		}
		return factory;
	}

}
