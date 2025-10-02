package com.DTO;

import java.util.Random;

import javax.persistence.Entity;
import javax.persistence.Id;
@Entity
public class BankDetails {
	@Id
	private int bankId;
	private String bankName;
	private String ifscCode;
	private long accountNumber;
	private String accountType;
	Random r=new Random();
	public BankDetails()
	{
		
	}
	
	public BankDetails(int bankId, String bankName, String ifscCode, long accountNumber, String accountType) {
		super();
		this.bankId = bankId;
		this.bankName = bankName;
		this.ifscCode = ifscCode;
		this.accountNumber = accountNumber;
		this.accountType = accountType;
	}
	

	public int getBankId() {
		return bankId;
	}

	public void setBankId(int bankId) {
		this.bankId = bankId;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public Random getR() {
		return r;
	}

	public void setR(Random r) {
		this.r = r;
	}

	@Override
	public String toString() {
		return "BankDetails [bankId=" + bankId + ", bankName=" + bankName + ", ifscCode=" + ifscCode
				+ ", accountNumber=" + accountNumber + ", accountType=" + accountType + ", r=" + r + "]";
	}
	

}
