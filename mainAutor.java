/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum23042026;

/**
 *
 * @author HP
 */
public class mainAutor {
    public static void main(String[]args){
        autor rin = new autor ("rinaldi munir","rinmunir@gmail.com",'m');
        System.out.println(rin);
        rin.setEmail("rinaldi@gmail.com");
        System.out.println(rin);
        System.out.println("name is:"+rin.getName());
        System.out.println("gender is:"+rin.getGender());
        System.out.println("email is:"+rin.getEmail());
    }
}
