/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proj1;

/**
 *
 * @author Chad
 */

import java.util.ArrayList;

public class Pizza implements Comparable<Pizza> {
    
    public enum CrustType {
        Plain, Butter, Garlic, GarlicButter, Cheese
    }
    
    public enum SizeType {
        Small, Medium, Large, XLarge, XXLarge, Party
    }
    
    private CrustType crust;
    private ArrayList<String> toppings;
    private SizeType size;

    //default constructor
    public Pizza() {
        this.crust = CrustType.Plain;
        this.toppings = new ArrayList<>();
        this.size = SizeType.Small;
    }
    // parametereized constructor
    public Pizza(CrustType crust, ArrayList<String> toppings, SizeType size) {
        this.crust = crust;
        this.toppings = toppings;
        this.size = size;
    }
    // getters & setters
    public CrustType getCrust() {
        return crust;
    }

    public void setCrust(CrustType crust) {
        this.crust = crust;
    }

    public ArrayList<String> getToppings() {
        return toppings;
    }

    public void setToppings(ArrayList<String> toppings) {
        this.toppings = toppings;
    }

    public SizeType getSize() {
        return size;
    }

    public void setSize(SizeType size) {
        this.size = size;
    }
    
    public void addTopping(String topping) {
        toppings.add(topping);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("This pizza has a ").append(crust).append(" crust and the following toppings:\n");
        if (toppings.isEmpty()) {
            sb.append("none");
        } else {
            for (String topping : toppings) {
                sb.append(topping).append("\n");
            }
        }
        return sb.toString(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Pizza)) return false;
        Pizza other = (Pizza) obj;
        return this.crust == other.crust && this.toppings.size() == other.toppings.size(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public int compareTo(Pizza other) {
        if (this.toppings.size() < other.toppings.size()) return -1;
        if (this.toppings.size() > other.toppings.size()) return 1;
       
        // same number of topings, compare crust
        return Integer.compare(getCrustRank(this.crust), getCrustRank(other.crust)); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    private int getCrustRank(CrustType crust) {
        switch (crust) {
            case Cheese: return 5;
            case GarlicButter: return 4;
            case Garlic: return 3;
            case Butter: return 2;
            case Plain: return 1;
            default: return 0;
        }
    }
    
    
    
}
