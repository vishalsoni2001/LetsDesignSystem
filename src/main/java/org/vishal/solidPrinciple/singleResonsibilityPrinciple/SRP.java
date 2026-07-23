package org.vishal.solidPrinciple.singleResonsibilityPrinciple;

import java.util.ArrayList;
import java.util.List;

class Product{
    String name;
    Double price;

    public Product(String name, Double price) {
        this.name = name;
        this.price = price;
    }
}

class ShoppingCart{

 List<Product> productList= new ArrayList<>();

 void addProduct(Product product)
 {
     productList.add(product);
 }
 public List<Product> getProduct()
 {
     return productList;
 }
 public double calculateTotal()
 {
     return productList.stream()
             .reduce(0.0, (total, product) -> total + product.price,
                     Double::sum);
 }


}
class ShoppingCartPrinter{

    ShoppingCart shoppingCart;

    public ShoppingCartPrinter(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void printInvoice()
    {
        System.out.println("Printing Invoice");
        for(Product p: shoppingCart.getProduct())
        {
            System.out.println(p.name + " - Rs " + p.price);
        }
        System.out.println("Total Invoice   - " + shoppingCart.calculateTotal());
    }


}
class ShoppingCartDBSaver
{
    ShoppingCart shoppingCart;

    public ShoppingCartDBSaver(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }
    public void saveInDb()
    {
        System.out.println("Saved to DB");
    }
}

public class SRP {
    public static void main(String[] args)
    {
       Product product=new Product("Mango",20.90);
       Product product2=new Product("Banana",10.90);

       ShoppingCart shoppingCart=new ShoppingCart();
       shoppingCart.addProduct(product);
       shoppingCart.addProduct(product2);

       ShoppingCartPrinter printer = new ShoppingCartPrinter(shoppingCart);
       printer.printInvoice();

       ShoppingCartDBSaver shoppingCartDBSaver = new ShoppingCartDBSaver(shoppingCart);
       shoppingCartDBSaver.saveInDb();


    }

}
