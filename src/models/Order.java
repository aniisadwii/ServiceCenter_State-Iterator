package models;

import java.util.Random;

import states.StatusPhase;
import states.WaitingPhase;

public class Order {
	private String name;
	private String brand;
	private String damage;
	private String id;
	private StatusPhase statusPhase;
	
	public Order(String name, String brand, String damage) {
		super();
		this.name = name;
		this.brand = brand;
		this.damage = damage;
		this.id = generateID();
		this.statusPhase = new WaitingPhase(this);
	}
	
	

	private String generateID() {
		Random rand = new Random();
		String charSet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		
		String id = "";
		
		for (int i = 0; i < 5; i++) {
			id += charSet.charAt(rand.nextInt(charSet.length()));
		}
		// TODO Auto-generated method stub
		return id;
	}
	
	public void displayInfo() {
		System.out.printf("ID: %s\n", id);
		System.out.printf("Name: %s\n", name);
		System.out.printf("Brand: %s\n", brand);
		System.out.printf("Type: %s\n", damage);
		System.out.printf("Status: %s\n", statusPhase.getPhaseInfo());
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getBrand() {
		return brand;
	}



	public void setBrand(String brand) {
		this.brand = brand;
	}



	public String getDamage() {
		return damage;
	}



	public void setDamage(String damage) {
		this.damage = damage;
	}



	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}



	public StatusPhase getStatusPhase() {
		return statusPhase;
	}



	public void setStatusPhase(StatusPhase statusPhase) {
		this.statusPhase = statusPhase;
	}
	
	
	
	
	

}
