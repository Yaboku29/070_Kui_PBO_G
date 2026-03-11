/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg070_kui_pbo_g;

import Exceptions.DataTidakValidException;
import java.util.Scanner;
import models.KamarDeluxe;
import models.KamarStandar;
import models.KamarSuite;
import models.Reservasi;
import models.Tamu;

/**
 *
 * @author Lab Informatika
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
//        Tamu pelanggan[]=new Tamu[100];
        Reservasi pelanggan[]=new Reservasi[100];
        Scanner input=new Scanner(System.in);
        int jumlah=0;
        while(true){
            System.out.println("======================OOP HOTEL=================");
            System.out.println("Pilih menu:");
            System.out.println("1. Reservasi kamar");
            System.out.println("2. keluar");
            System.out.println("Masukkan pilihan");
            int pilihan=input.nextInt();
            input.nextLine();
            if(pilihan==1){
                System.out.println("Masukkan nama               : ");
                String namaPelanggan=input.nextLine();
                System.out.println("Masukkan NIK                : ");
                String NIKPelangan=input.nextLine();
                System.out.println("Masukkan nomor telepon Anda : ");
                String nomorPelanggan=input.nextLine();
                Tamu tamu=new Tamu(namaPelanggan,NIKPelangan,nomorPelanggan);
                System.out.println("Masukkan Kode: ");
                String kodeReser=input.nextLine();
                System.out.println("Lama menginap");
                int pelangganLamaMenginap=input.nextInt();
                System.out.println("Masukkan pilihan kamar");
                System.out.println("1. Standard");
                System.out.println("2. Deluxe");
                System.out.println("3. Suite");
                int pilKamar=input.nextInt();
                Reservasi temp=new KamarStandar(kodeReser, tamu, pelangganLamaMenginap);
                try {
                    temp.cekSyarat(kodeReser,pelangganLamaMenginap);
                    
                } catch (DataTidakValidException e) {
                    System.out.println(e.getMessage());
                }
                
                if(pilKamar==1){
                    pelanggan[jumlah++]=new KamarStandar(NIKPelangan, tamu, pelangganLamaMenginap);
                }
                else if(pilKamar==2){
                    pelanggan[jumlah++]=new KamarDeluxe(NIKPelangan, tamu, pelangganLamaMenginap);
                }
                else if(pilKamar==3){
                    pelanggan[jumlah++]=new KamarSuite(NIKPelangan, tamu, pelangganLamaMenginap);
                }
                else {
                    System.out.println("Masukkan jenis kamar yang benar");
                }
            }
            else if(pilihan==2)break;
            else{
                System.out.println("Masukkan pilihan yang benar");
            }
            
        }
        if(jumlah==0){
            System.out.println("DATA KOSONH");
        }
        for(int i=0;i<jumlah;i++){
            System.out.println("Kode            :"+ pelanggan[i].getKode());
            System.out.println("Nama            :"+ pelanggan[i].getTamu().getNama());
            System.out.println("NIK             :"+ pelanggan[i].getTamu().getNIK());
            System.out.println("Nomor           :"+ pelanggan[i].getTamu().getNomor());
            System.out.println("Total Tagihan   : RP."+pelanggan[i].hitungTagihan());
        }
    }
    
}
