package onlineShoppingOrderManagementSystem;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class ShoppingMain {

	public static void main(String[] args) {
		
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("dev");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		Customer c3 = new Customer();
		c3.setCustomerid(1);
		c3.setCustomerName("Renu");
		c3.setEmail("Renu.gmail.com");
		
		Customer c4 = new Customer();
		c4.setCustomerid(2);
		c4.setCustomerName("melu");
		c4.setEmail("melu.gmail.com");
		
		Order o4 = new Order();
		o4.setOrderid(1);
		o4.setProductName("Shoes");
		o4.setQuantity(1.0);
		o4.setPrice(300);
		
		Order o5 = new Order();
		o5.setOrderid(2);
		o5.setProductName("Kurta Set");
		o5.setQuantity(2.0);
		o5.setPrice(1000);
		
		Order o6 = new Order();
		o6.setOrderid(3);
		o6.setProductName("Coolers");
		o6.setQuantity(7.0);
		o6.setPrice(700);
		
		c3.getOrderList().add(o4);
		c4.getOrderList().add(o6);
		c3.getOrderList().add(o5);
		
		o4.setCustomer(c3);
		o5.setCustomer(c3);
		o6.setCustomer(c4);
		
		transaction.begin();
		manager.persist(c3);
		manager.persist(c4);
		manager.persist(o4);
		manager.persist(o5);
		manager.persist(o6);
		transaction.commit();	
		
		System.out.println("Customer and Order details stored successfully");


        System.out.println("\n----- Customer Details -----");

        Customer customer = manager.find(Customer.class, 4);

        System.out.println("Customer ID : " + customer.getCustomerid());
        System.out.println("Customer Name : " + customer.getCustomerName());
        System.out.println("Email : " + customer.getEmail());

        System.out.println("\nOrders Placed:");

        for (Order order : customer.getOrderList()) {

            System.out.println("Order ID : " + order.getOrderid());
            System.out.println("Product : " + order.getProductName());
            System.out.println("Quantity : " + order.getQuantity());
            System.out.println("Price : " + order.getPrice());

            System.out.println("-------------------");
        }

        System.out.println("\n----- Order Details -----");

        Order order = manager.find(Order.class,5);

        System.out.println("Order ID : " + order.getOrderid());
        System.out.println("Product : " + order.getProductName());
        System.out.println("Quantity : " + order.getQuantity());
        System.out.println("Price : " + order.getPrice());

        System.out.println("\nCustomer Who Placed Order:");

        Customer orderCustomer = order.getCustomer();

        System.out.println("Customer ID : " + orderCustomer.getCustomerid());
        System.out.println("Customer Name : " + orderCustomer.getCustomerName());
        System.out.println("Email : " + orderCustomer.getEmail());

        manager.close();
        factory.close();
		
	}

}
