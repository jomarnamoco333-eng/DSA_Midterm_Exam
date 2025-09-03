/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Cellphones {
    public String name;
    public String color;
    public double price;

  
    
    public Cellphones(){
        
    }
    @Override
   public String toString(){
 String info = String.format(
         "Name &-15s COLOR: &s \t PRICE: &.2F",
         name, color, price
         
    );
   return info;
   
   }
}
   
    