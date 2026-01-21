package com.syntecxhub.app;

import java.util.ArrayList;
import java.util.List;

public class Bill {

	private List<OrderItem> orderItems = new ArrayList<OrderItem>();
	
	private static final double GST_RATE = 0.05; //5% GST
	
	// add item to bill
	public void addItem(MenuItem item , int quantity)
	{
		orderItems.add(new OrderItem(item, quantity));
	}
	
	//remove item from bill
	public void removeItem(int itemId)
	{
		orderItems.removeIf(order -> order.getMenuItem().getItemId() == itemId);
	}
	
	//calculate subTotal
	public double calculateSubtotal()
	{
		double subTotal = 0;
		for(OrderItem order : orderItems)
		{
			subTotal += order.getTotalPrice();
		}
		return subTotal;
	}
	
	//calculate gst
	public double calculateGst()
	{
		return calculateSubtotal() * GST_RATE;
	}
	
	//calculate total bill
	public double calculateTotal()
	{
		return calculateSubtotal() + calculateGst();
	}
	
	//
	public void printReceipt()
	{

		        if (orderItems.isEmpty()) {
		            System.out.println("No items in bill");
		            return;
		        }

		        System.out.println("\n---------------- RECEIPT ----------------");

		        for (OrderItem order : orderItems) {
		            System.out.printf("%s x %d = ₹%.2f%n",
		                    order.getMenuItem().getName(),
		                    order.getQuantity(),
		                    order.getTotalPrice());
		        }

		        System.out.printf("Subtotal: ₹%.2f%n", calculateSubtotal());
		        System.out.printf("GST (5%%): ₹%.2f%n", calculateGst());
		        System.out.printf("Total Bill: ₹%.2f%n", calculateTotal());

		        System.out.println("-----------------------------------------");
	}
}
