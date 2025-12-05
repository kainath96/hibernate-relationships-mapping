package hiber2;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="customer_details")
public class Customer_Details {

	@Id
	@Column(name="id")
	private int id;
	
	@Column(name="email")
	private String email;
	
	@Column(name="address")
	private String address;
	
	@Column(name="number")
	private int number;

	@OneToOne(mappedBy="custDetails", cascade=CascadeType.ALL)
	private Customer customer;
	
	public Customer_Details() {
		// TODO Auto-generated constructor stub
	}

	public Customer_Details(int id, String email, String address, int number) {
		super();
		this.id = id;
		this.email = email;
		this.address = address;
		this.number = number;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	
	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	@Override
	public String toString() {
		return  id + " " + email + " " + address + " "  + number;
	}
	

	
	
	
}
