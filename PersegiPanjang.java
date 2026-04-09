/*
NAMA : BARIQ ARHABURRIZQI / NO BP : 2501083019
DESKRIPSI : Menghitung Luas Persegi Panjang
 */
package Kamis_02042026;
public class PersegiPanjang {
        //Atribut variabel
        int panjang;
        int lebar;
            
        //constructor kosong
        PersegiPanjang(){
    }
            //overloading = constructor sama
        PersegiPanjang(int p,int l){
            panjang=p;
            lebar=l;
            
        }
        //method dengan nilai kembalian
        int HitungLuas(){
            return(panjang*lebar);
        } 
        int Hitungkel(){
            return(2*(panjang+lebar));
        }
        //method tanpa kembalian
        void TampilData(){
            System.out.println("panjang persegi panjang ="+panjang);
            System.out.println("pebar Persegi panjang ="+lebar);
            System.out.println("Luas persegi panjang ="+HitungLuas());
            System.out.println("Keliling             ="+Hitungkel());
            
        
        }
    
}
