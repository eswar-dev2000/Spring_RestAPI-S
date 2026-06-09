package com.nit.model;

import lombok.Data;

@Data
public class Customer {
	private Integer cno;
	private String cname;
	private String addrs;
	private Double billAmt;
	public Customer(Integer cno, String cname, String addrs, Double billAmt) {
		super();
		this.cno = cno;
		this.cname = cname;
		this.addrs = addrs;
		this.billAmt = billAmt;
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
	public String getAddrs() {
		return addrs;
	}
	public void setAddrs(String addrs) {
		this.addrs = addrs;
	}
	public Double getBillAmt() {
		return billAmt;
	}
	public void setBillAmt(Double billAmt) {
		this.billAmt = billAmt;
	}
	@Override
	public String toString() {
		return "Customer [cno=" + cno + ", cname=" + cname + ", addrs=" + addrs + ", billAmt=" + billAmt + "]";
	}
	

}
