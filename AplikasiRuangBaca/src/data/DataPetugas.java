/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import model.Petugas;
import java.util.ArrayList;
/**
 *
 * @author satri
 */
public class DataPetugas {
    private ArrayList<Petugas> petugas;

    public DataPetugas() {
        petugas = new ArrayList<>();
    }
    
    public ArrayList<Petugas> inisialisasiData(){   
        petugas.add(new Petugas("001", "Kristian", "082123456789", 
                         "kristian", "rahasia"));
        petugas.add(new Petugas("002","Pranu","08198765421","pranu","rahasia"));
        return petugas;
    }
    
    public void cetakDataPetugas(){
        for (int i = 0; i < this.petugas.size(); i++) {
            System.out.println("Daftar Petugas Ruang Baca : ");
            System.out.println("Petugas ke-"+(i+1) );
            System.out.println("Nama : " + this.petugas.get(i).getNama());
        }
    }
}
