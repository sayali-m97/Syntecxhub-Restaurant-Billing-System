package com.syntecxhub.app;

import java.util.HashMap;
import java.util.Map;

public class Restaurant {

	private Map<Integer, MenuItem> menu = new HashMap<Integer, MenuItem>();
	
	public void addMenuItem(int itemId , String name , double price)
	{
		menu.put(itemId, new MenuItem(itemId, name, price));
	}
	
	public void removeMenuItem(int itemId)
	{
		menu.remove(itemId);
	}
	
	public MenuItem getMenuItem(int itmeId)
	{
		if(!menu.containsKey(itmeId))
		{
			throw new IllegalArgumentException("Invalid Menu Item ID");
		}
		
		return menu.get(itmeId);
	}
	
	public void displayMenu()
	{
		System.out.println("-----------------Menu-----------------");
		System.out.println("-------------------------------------------");
		for(MenuItem item : menu.values())
		{
			System.out.printf("%d.%s - ₹%.2f%n",item.getItemId(),item.getName(),item.getPrice());
		}
		System.out.println("-------------------------------------------");
	}
}
