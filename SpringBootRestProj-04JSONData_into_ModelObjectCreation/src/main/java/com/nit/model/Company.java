package com.nit.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Company {
	private Integer cno;
	private String cname;
	private String addrs;
	private Double billamt;
	
	public Company(Integer cno, String cname, String addrs, Double billamt) {
		super();
		this.cno = cno;
		this.cname = cname;
		this.addrs = addrs;
		this.billamt = billamt;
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
	public Double getBillamt() {
		return billamt;
	}
	public void setBillamt(Double billamt) {
		this.billamt = billamt;
	}
	@Override
	public String toString() {
		return "Company [cno=" + cno + ", cname=" + cname + ", addrs=" + addrs + ", billamt=" + billamt + "]";
	}
	

}
