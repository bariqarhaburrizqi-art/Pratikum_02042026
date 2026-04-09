/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Kamis_02042026;
import java.util.Scanner;
public class MainPersegiPanjang {
    public static void main(String[] args) {
        //object ppl menggunakan constructor 1
        PersegiPanjang pp1 = new PersegiPanjang();
        pp1.panjang = 10;
        pp1.lebar = 7;
        pp1.TampilData();
        System.out.println("Akses Method dalam main class");
        System.out.println("Luas persegi panjang ="+pp1.HitungLuas());
        System.out.println("Keliling = "+pp1.Hitungkel());
        
        System.out.println();
        pp1.TampilData();
        
        //object pp2 constructor 2
        PersegiPanjang pp2 = new PersegiPanjang(19,10);
        System.out.println("Akses Method dalam main class");
        System.out.println("Luas persegi panjang ="+pp2.HitungLuas());
        System.out.println("Keliling = "+pp2.Hitungkel());

        System.out.println();
        pp2.TampilData();
        
       
        //object pp3
        
        System.out.println("\nPanjang dan lebar input user");
        Scanner input = new Scanner (System.in);
        int  p;
        int l;
        System.out.print("Masukkan panjang :");
        p = input.nextInt();
        System.out.print("Masukkan Lebar :");
        l = input.nextInt();
        
         PersegiPanjang pp3 = new PersegiPanjang(p,l);
        
        System.out.println();
        pp3.TampilData();
       
    }
    
}
