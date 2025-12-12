package main;

import java.awt.Choice;
import java.util.ArrayList;
import java.util.Scanner;

import iterators.FIFOIterator;
import models.Order;

public class Main {
	Scanner sc = new Scanner(System.in);
	ArrayList<Order> orders = new ArrayList<>();
	
	public static void main(String[] args) {
		new Main();
	}
	
	public Main() {
		while(true) {
			System.out.println("Service Center");
			System.out.println("===============");
			System.out.println("1. Request New Service");
			System.out.println("2. View Service Status");
			System.out.println("3. Exit");
			System.out.print(">>");
			int choice = sc.nextInt();
			sc.nextLine();
		
		switch(choice) {
			case 1:
				requestService();
				break;
			case 2:
				viewService();
				break;
			case 3:
				System.exit(0);
			default:
				System.out.println("Invalid choice");
				break;
			}	
		}
	}

	private void viewService() {
		if(orders.isEmpty()) {
			System.out.println("No data submitted");
			return;
		}
		
		FIFOIterator<Order> iterator = new FIFOIterator<>(orders);
		while(iterator.hasNext()) {
			Order currentOrder = iterator.getNext();
			
			currentOrder.displayInfo();
			System.out.println();
			
			String choice = "";
			do {
				System.out.println("Process next status? Y | N: ");
				choice = sc.nextLine();
			} while (!choice.equals("Y") && !choice.equals("N"));
			
			if(choice.equals("Y")) {
				currentOrder.getStatusPhase().changePhase();
			}else {
				return;
			}
		}
	
		
	}

	private void requestService() {
		String nama;
		do {
			System.out.println("Input nama: ");
			nama = sc.nextLine();
		} while (nama.isEmpty());
		
		String brand;
		do {
			System.out.println("Input brand: ");
			brand = sc.nextLine();
		} while (brand.length() < 3);
		
		String damage;
		do {
			System.out.println("Input damage type: [Software | Hardware]");
			damage = sc.nextLine();
		} while (!damage.equals("Software") && !damage.equals("Hardware"));
		
		Order newOrder = new Order(nama, brand, damage);
		orders.add(newOrder);
		System.out.println("Data submitted!");
		
	}

}
