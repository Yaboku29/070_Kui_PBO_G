/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Lab Informatika
 */
public class KamarStandar extends Reservasi{
    public KamarStandar(String NIK,Tamu tamu,int lamaMenginap){
        super(NIK,tamu,lamaMenginap);
    }
    @Override
    public double hitungTagihan(){
        return getLamaMenginap()*400000;
    }
}
