package com.syntecxhub.app;

public class OrderItem {

	private MenuItem menuItem;
	
	private int quantity;

	public OrderItem(MenuItem menuItem, int quantity) {
		if(quantity <= 0)
		{
			throw new IllegalArgumentException("Quantity must be position");
		}
		this.menuItem = menuItem;
		this.quantity = quantity;
	}

	public double getTotalPrice()
	{
		return menuItem.getPrice() * quantity;
	}
	
	public MenuItem getMenuItem()
	{
		return menuItem;
	}
	
	public int getQuantity()
	{
		return quantity;
	}
}
