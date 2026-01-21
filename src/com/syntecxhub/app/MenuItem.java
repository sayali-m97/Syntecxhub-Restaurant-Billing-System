package com.syntecxhub.app;

public class MenuItem {

	private int itemId;
	
	private String name;
	
	private double price;

	public MenuItem(int itemId, String name, double price) {
		if(price <= 0 )
		{
			throw new IllegalArgumentException("Price must be positive");
		}
		this.itemId = itemId;
		this.name = name;
		this.price = price;
	}

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
}
