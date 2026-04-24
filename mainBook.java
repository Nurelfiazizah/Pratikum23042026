/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum23042026;

/**
 *
 * @author HP
 */
public class mainBook {
    public static void main (String []args){
        autor rin = new autor ("rinaldi munir","rinaldi@gmail.com",'m');
        System.out.println(rin);
        book dummyBook = new book("algoritma dan pemograman",rin, 98000,99);
        System.out.println(dummyBook);
        
        dummyBook.setPrice(120000);
        dummyBook.setQty(88);
        System.out.println("name is:"+dummyBook.getName());
        System.out.println("price is:"+dummyBook.getPrice());
        System.out.println("qty is:"+dummyBook.getQty());
        System.out.println("autor is:"+dummyBook.getAutor());
        System.out.println("autor name is:"+dummyBook.getAutor().getName());
        System.out.println("email autor is:"+dummyBook.getAutor().getEmail());
        System.out.println("autor's gender is:"+dummyBook.getAutor().getGender());
        
        book moreDummyBook = new book("java funtuk dummy",
            new autor("peter lee","peter@nowhere.com",'m'),19.99, 8);
        System.out.println(moreDummyBook);
        
        
    }
}
