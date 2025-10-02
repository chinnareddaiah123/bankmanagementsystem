package com.DTO;

import javax.annotation.Generated;
import javax.persistence.*;
@Entity
public class CustomerDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int customerId;
    @Column(name = "Customer_Name")
	private String name;
    @Column(name="Mobile_Number")
	private long mobilenumber;
    @Column(name="Customer_Address")
	private String address;
    @Column(name="Customer_Password")
	private String pasword;
	public CustomerDetails()
	{
		
	}
	public CustomerDetails(int customerId, String name, long mobilenumber, String address, String pasword) {
		super();
		this.customerId = customerId;
		this.name = name;
		this.mobilenumber = mobilenumber;
		this.address = address;
		this.pasword = pasword;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getMobilenumber() {
		return mobilenumber;
	}
	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPasword() {
		return pasword;
	}
	public void setPasword(String pasword) {
		this.pasword = pasword;
	}
	@Override
	public String toString() {
		return "CustomerDetails [customerId=" + customerId + ", name=" + name + ", mobilenumber=" + mobilenumber
				+ ", address=" + address + ", pasword=" + pasword + "]";
	}
}
