/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kamis_02042026;
public class Mahasiswa {
    String nama,nobp ;
    Double UTS,tugas,UAS;
    
    Mahasiswa(){
        
}
    
    Mahasiswa(double uts,double uas, double tgas){
        UTS = uts;
        tugas = tgas;
        UAS = uas;
   
    }
    double NilaiAkhir(){
        return((0.25*tugas)+(0.35*UTS)+(0.4*UAS));
    }
    void Tampilkan(){
    System.out.println("Nilai akhir ="+NilaiAkhir ());
    }
    
              
    
}
