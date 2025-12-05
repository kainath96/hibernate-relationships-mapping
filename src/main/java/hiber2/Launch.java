package hiber2;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Launch {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Customer.class);
		cfg.addAnnotatedClass(Customer_Details.class);
		cfg.addAnnotatedClass(Orders.class);
		SessionFactory sessionFactory = cfg.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction t = session.beginTransaction();
//one to one mapping
//		Customer cd = new Customer();
//		cd.setId(3); 
//		cd.setName("sam");
//		Customer_Details custDetails = new Customer_Details(103, "sam@123", "delhi", 9658742);
//		cd.setCustDetails(custDetails);
//		session.save(cd);
	
//		one to many mapping
//		Orders o1 = new Orders(501,"veg biryani",450);
//		Orders o2 = new Orders(502,"pizza",200);
//		Orders o3 = new Orders(503,"gulab jamun ",50);
//		
//		Customer c = session.get(Customer.class, 2);
//		
//		o1.setCustomer(c);
//		o2.setCustomer(c);
//		o3.setCustomer(c);
//		
//		session.save(o1);
//		session.save(o2);
//		session.save(o3);

//		getting order details 
		
//		Orders o = session.get(Orders.class, 502);
//		System.out.println(o);
//		
//		t.commit();
		
//		getting order details along with customer details
		
//		Orders o = session.get(Orders.class, 503);
//		Customer c = o.getCustomer();
//		System.out.println(o);
//		System.out.println(c);

//      getting details of order along with customer and customer details

//		Orders o = session.get(Orders.class, 501);
//		Customer c = o.getCustomer();
//		Customer_Details cd = c.getCustDetails();
//		System.out.println(o);
//		System.out.println(c);
//		System.out.println(cd);

//	Many to one 
		
		Customer c = session.get(Customer.class, 101);
		System.out.println(c);
		
        List<Orders> list = c.getOrders();
        
        for(Orders o :list) {
        	System.out.println(o);
        }
	}

}
