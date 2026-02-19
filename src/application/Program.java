package application;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;


import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

public class Program {
   public static void main(String[] args) {
		Locale.setDefault(Locale.US);   
		Scanner sc = new Scanner(System.in);
			
		List<Product> list = new java.util.ArrayList<>();

		System.out.print("Enter number of products: ");
		int n = sc.nextInt();
		for (int i=1; i<=n; i++) {
			System.out.println("Product #" + i + " data:");
			System.out.print("Common, used or imported (c/u/i)? ");
			char response = sc.next().charAt(0);
			System.out.print("Name: ");
			sc.nextLine();	
			String name = sc.nextLine();
			System.out.print("Price: ");	
			double price = sc.nextDouble();
			if (response == 'c') {
				list.add(new Product(name, price));
			}
			else if (response == 'u') {
				System.out.print("Manufacture date (DD/MM/YYYY): ");
				String manufactureDate = sc.next();
				list.add(new UsedProduct(name, price, manufactureDate));
			}
			else {
				System.out.print("Customs fee: ");
				double customsFee = sc.nextDouble();
				list.add(new ImportedProduct(name, price, customsFee));
			}	
	}

		System.out.println();
		System.out.println("PRICE TAGS:");
		for (Product prod : list) {
			System.out.println(prod.priceTag());
		}
	sc.close();
  }
}
