/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum23042026;

/**
 *
 * @author HP
 */
public class book {
    private final String name;
    private final autor autor;
    private double price;
    private int qty;
    
    public book (String name, autor autor, double price, int qty){
        this.name=name;
        this.autor=autor;
        this.price=price;
        this.qty=qty;
    }
    public String getName(){
        return name;
    }
    public autor getAutor(){
        return autor;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public int getQty(){
        return qty;
    }
    public void setQty(int qty){
        this.qty=qty;
    }
    public String toString(){
        return"'"+name+"'by"+autor;//autor.toString
    }
}
