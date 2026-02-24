package www.asterisc.in.Maven_hb;

import org.hibernate.Session;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import www.asterisc.in.Maven_hb.model.*;

public class App 
{
    public static void main( String[] args )
    {
       
    	Configuration c=new Configuration();
		c.configure("hibernate.cfg.xml");
		
		
		SessionFactory sf=c.buildSessionFactory();
		Session s=sf.openSession();
		
		Student st=new Student(109,"omkar","Lakhandur");
		
		Transaction tx=s.beginTransaction();
		
		s.save(st);
		
		tx.commit();
		s.close();
		
		System.out.println("Data Inserted");
    	
 
    	
    	
    }
}
