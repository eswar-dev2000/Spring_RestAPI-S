package com.nit.model;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Customer {
	private Integer cno;
	private String cname;
	private Double billAmt;
	private String[] favcols;
	private List<String> nickNames;
	private Set<Long> phoneNumbers;
	private Map<String,Object> iddetails;
	//Has a relationship
	private Company company;
	public Customer(Integer cno, String cname, Double billAmt, String[] favcols, List<String> nickNames,
			Set<Long> phoneNumbers, Map<String, Object> iddetails, Company company) {
		super();
		this.cno = cno;
		this.cname = cname;
		this.billAmt = billAmt;
		this.favcols = favcols;
		this.nickNames = nickNames;
		this.phoneNumbers = phoneNumbers;
		this.iddetails = iddetails;
		this.company = company;
	}
	public Integer getCno() {
		return cno;
	}
	public void setCno(Integer cno) {
		this.cno = cno;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public Double getBillAmt() {
		return billAmt;
	}
	public void setBillAmt(Double billAmt) {
		this.billAmt = billAmt;
	}
	public String[] getFavcols() {
		return favcols;
	}
	public void setFavcols(String[] favcols) {
		this.favcols = favcols;
	}
	public List<String> getNickNames() {
		return nickNames;
	}
	public void setNickNames(List<String> nickNames) {
		this.nickNames = nickNames;
	}
	public Set<Long> getPhoneNumbers() {
		return phoneNumbers;
	}
	public void setPhoneNumbers(Set<Long> phoneNumbers) {
		this.phoneNumbers = phoneNumbers;
	}
	public Map<String, Object> getIddetails() {
		return iddetails;
	}
	public void setIddetails(Map<String, Object> iddetails) {
		this.iddetails = iddetails;
	}
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	@Override
	public String toString() {
		return "Customer [cno=" + cno + ", cname=" + cname + ", billAmt=" + billAmt + ", favcols="
				+ Arrays.toString(favcols) + ", nickNames=" + nickNames + ", phoneNumbers=" + phoneNumbers
				+ ", iddetails=" + iddetails + ", company=" + company + "]";
		


}
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}
}
