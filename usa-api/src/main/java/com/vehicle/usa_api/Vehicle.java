package com.vehicle.usa_api;
import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "vh_no")
    private String vhNo;
    private String make;
    private String model;
    private int year;
	
	public Long getId() {
		return id;
	}
    public void setId(Long id) {
		this.id = id;
	}
	public String getVhNo() {
		return vhNo;
	}
	public void setVhNo(String vhNo) {
		this.vhNo = vhNo;
	}
	
	public String getMake() {
		return make;
	}
	
	public void setMake(String make) {
		this.make = make;
	}
	
	public String getModel() {
		return model;
	}
	
	public void setModel(String model) {
		this.model = model;
	}
	
	public int getYear() {
		return year;
	}
	
	public void setYear(int year) {
		this.year = year;
	}

}