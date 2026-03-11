/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import Services.LayananEksklusif;

/**
 *
 * @author Lab Informatika
 */
public class KamarDeluxe extends Reservasi implements LayananEksklusif{
    public KamarDeluxe(String NIK, Tamu tamu,int lamaMenginap){
        super(NIK, tamu, lamaMenginap);
    }
    @Override
    public double hitungTagihan(){
        return getLamaMenginap()*700000;
    }
    @Override
    public void fasilitasTambahan(){
        System.out.println("Sarapan Prasmanan");
    }
    
}
