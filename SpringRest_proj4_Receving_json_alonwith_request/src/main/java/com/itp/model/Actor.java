package com.itp.model;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Actor {
   private Integer id;
   private String name;
   private String address;
  
   //more deatils of Actor
   private float remunatation;
   private String category;
   private String[] favColors;
   private List<String>friends;
   private Set<Long>phones;
   private Map<String,Object>idDetails;
   private Vehicle vehicle;
   public Integer getId() {
	return id;
   }
   public void setId(Integer id) {
	this.id = id;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public String getAddress() {
	return address;
   }
   public void setAddress(String address) {
	this.address = address;
   }
   
   public float getRemunatation() {
	return remunatation;
   }
   public void setRemunatation(float remunatation) {
	this.remunatation = remunatation;
   }
   public String getCategory() {
	return category;
   }
   public void setCategory(String category) {
	this.category = category;
   }
   public String[] getFavColors() {
	return favColors;
   }
   public void setFavColors(String[] favColors) {
	this.favColors = favColors;
   }
   public List<String> getFriends() {
	return friends;
   }
   public void setFriends(List<String> friends) {
	this.friends = friends;
   }
   public Set<Long> getPhones() {
	return phones;
   }
   public void setPhones(Set<Long> phones) {
	this.phones = phones;
   }
   public Map<String, Object> getIdDetails() {
	return idDetails;
   }
   public void setIdDetails(Map<String, Object> idDetails) {
	this.idDetails = idDetails;
   }
   public Vehicle getVehicle() {
	return vehicle;
   }
   public void setVehicle(Vehicle vehicle) {
	this.vehicle = vehicle;
   }
   @Override
   public String toString() {
	return "Actor [id=" + id + ", name=" + name + ", address=" + address + ", remunatation=" + remunatation
			+ ", category=" + category + ", favColors=" + Arrays.toString(favColors) + ", friends=" + friends
			+ ", phones=" + phones + ", idDetails=" + idDetails + ", vehicle=" + vehicle + "]";
   }
   public Actor() {
   }
   public Actor(Integer id, String name, String address, float remunatation, String category) {
	super();
	this.id = id;
	this.name = name;
	this.address = address;
	this.remunatation = remunatation;
	this.category = category;
   }
   
}