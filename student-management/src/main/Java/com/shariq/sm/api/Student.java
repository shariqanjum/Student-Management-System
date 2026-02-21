package com.shariq.sm.api;

public class Student {
	
	private int id;
	private String name;
	private Long mobile;
	private String country;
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
	
	public Long getMobile() {
		return mobile;
	}
	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", mobile=" + mobile + ", country=" + country + "]";
	}
	
	
	//without toString()
	/*
	 * com.shariq.sm.api.Student@3a4b9093 com.shariq.sm.api.Student@746932e9
	 * com.shariq.sm.api.Student@115bbf8 com.shariq.sm.api.Student@540ab9f1
	 */
	
	
	
	// with toString() we get data like this
	/*Student [id=1, name=Ayaan, mobile=98989898, country=India]
Student [id=2, name=Haaris, mobile=87878787, country=Russia]
Student [id=3, name=Shamiq, mobile=76767676, country=Saudi]
Student [id=4, name=Ayera, mobile=65656565, country=India]*/

}
