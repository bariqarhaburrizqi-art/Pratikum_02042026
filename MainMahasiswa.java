/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Kamis_02042026;
import java.util.Scanner;
public class MainMahasiswa {
    public static void main(String[] args) {
        Mahasiswa pp1 = new Mahasiswa();
        pp1.nama = "Bariq Arhaburrizqi";
        pp1.nobp = "2501083019";
        System.out.println("Nama ="+pp1.nama);
        System.out.println("NoBp ="+pp1.nobp);
        

        
        Scanner input = new Scanner (System.in);
        double tugas,UTS,UAS ;
        System.out.print("Masukkan Nilai Tugas =");
        tugas = input.nextInt();
        System.out.print("Masukkan Nilai UTS =");
        UTS = input.nextInt();
        System.out.print("Masukkan Nilai UAS =");
        UAS = input.nextInt();
        
        Mahasiswa pp2 = new Mahasiswa(tugas,UTS,UAS);
        pp2.Tampilkan();

        
    }
    
}
