/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proj1;

import java.util.ArrayList;

/**
 *
 * @author Chad
 */
public class PizzaDemo {
    public static void main(String[] args) {
        
        ArrayList<String> toppings1 = new ArrayList<>();
        toppings1.add("cheese");
        toppings1.add("impossible sausage");
        
        ArrayList<String> toppings2 = new ArrayList<>();
        toppings2.add("onion");
        toppings2.add("green pepper");
        toppings2.add("nori & capers");
        
        Pizza pizza1 = new Pizza(Pizza.CrustType.Butter, toppings1, Pizza.SizeType.Medium);
        Pizza pizza2 = new Pizza(Pizza.CrustType.Garlic, toppings2, Pizza.SizeType.Large);
        
        System.out.println(pizza1);
        System.out.println(pizza2);
        
        System.out.println("Pizza1 equals Pizza2? " + pizza1.equals(pizza2));
        System.out.println("Compare Pizza1 to Pizza2: " + pizza1.compareTo(pizza2));
            
             
    }
    
}
