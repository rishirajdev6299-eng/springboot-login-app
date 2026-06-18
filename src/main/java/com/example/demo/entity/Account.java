package com.example.demo.entity;
import jakarta.persistence.*;
@Entity
@Table(name ="accounts")
public class Account {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ID")
	private Integer id;
	
	@Column(name="ACCOUNTNO")
    private int accountNo;
	
	@Column(name="ACCOUNTTYPE")
	private String accountType;
	
	@Column(name="NAME")
    private String name;
	
	@Column(name="EMAIL")
    private String email;
	
	@Column(name="PHONE")
    private String phone;
	
	@Column(name="ADDRESS")
    private String address;
	
	@Column(name="BALANCE")
	private Double balance;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public int getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(int accountNo) {
		this.accountNo = accountNo;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	public Double getBalance() {
	    return balance;
	}

	public void setBalance(Double balance) {
	    this.balance = balance;
	}
   
}
