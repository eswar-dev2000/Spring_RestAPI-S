package com.nit.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "Rest_Tourist")
@Data
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
public class Tourist {
	@Id
	@SequenceGenerator(name = "gen1", sequenceName = "tid", initialValue = 1001, allocationSize = 1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	private Integer tid;
	@Column(length = 30)
	@Nonnull
	private String tname;
	@Column(length = 30)
	@Nonnull
	private String city;
	@Column(length = 30)
	@Nonnull
	private String packageType;
	@Column(length = 30)
	@Nonnull
	private Double burget;

	public Tourist(Integer tid, String tname, String city, String packageType, Double burget) {
		super();
		this.tid = tid;
		this.tname = tname;
		this.city = city;
		this.packageType = packageType;
		this.burget = burget;
	}

	public Tourist() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getTid() {
		return tid;
	}

	public void setTid(Integer tid) {
		this.tid = tid;
	}

	public String getTname() {
		return tname;
	}

	public void setTname(String tname) {
		this.tname = tname;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPackageType() {
		return packageType;
	}

	public void setPackageType(String packageType) {
		this.packageType = packageType;
	}

	public Double getBurget() {
		return burget;
	}

	public void setBurget(Double burget) {
		this.burget = burget;
	}

	@Override
	public String toString() {
		return "Tourist [tid=" + tid + ", tname=" + tname + ", city=" + city + ", packageType=" + packageType
				+ ", burget=" + burget + "]";
	}

}
