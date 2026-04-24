/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pratikum23042026;

/**
 *
 * @author HP
 */
public class Mainpoint {
    public static void main(String[] args) {

        // Membuat objek Point
        point p1 = new point(3, 4);
        point p2 = new point(6, 8);

        // Menampilkan data awal
        System.out.println("Point 1: " + p1);
        System.out.println("Point 2: " + p2);

        // Mengambil nilai
        System.out.println("X p1: " + p1.getX());
        System.out.println("Y p1: " + p1.getY());

        // Mengubah nilai
        p1.setX(10);
        p1.setY(20);

        System.out.println("Setelah diubah:");
        System.out.println("Point 1: " + p1);

        // Hitung jarak (kalau ada method distance)
        System.out.println("Jarak p1 ke p2: " + p1.distance(p2));
    }
}