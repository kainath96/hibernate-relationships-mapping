package hiber2;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="customer")
public class Customer {
	
	@Id
	@Column(name="id")
	private int id;
	
	@Column(name="name")
	private String name;
	
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name = "cust_Details")
	private Customer_Details custDetails;
	
	@OneToMany(mappedBy="customer", cascade= {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH})
	private List<Orders> orders;
	
	public Customer_Details getCustDetails() {
		return custDetails;
	}

	public void setCustDetails(Customer_Details custDetails) {
		this.custDetails = custDetails;
	}

	public Customer() {
		// TODO Auto-generated constructor stub
	}

	public Customer(int id, String name,Customer_Details custDetails) {
		super();
		this.id = id;
		this.name = name;
		this.custDetails= custDetails;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	

	public List<Orders> getOrders() {
		return orders;
	}

	public void setOrders(List<Orders> orders) {
		this.orders = orders;
	}

	@Override
	public String toString() {
		return id + " " + name ;
	}
	
		
}
