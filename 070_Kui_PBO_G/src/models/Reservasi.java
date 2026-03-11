/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import Exceptions.DataTidakValidException;

/**
 *
 * @author Lab Informatika
 */
public abstract class Reservasi {
    private String kode;
    private Tamu tamu;
    private int lamaMenginap;
    
    protected Reservasi(String kode, Tamu tamu,int lamaMenginap){
        this.kode=kode;
        this.tamu=tamu;
        this.lamaMenginap=lamaMenginap;
    }
    protected int getLamaMenginap(){
        return lamaMenginap;
    }
    public abstract double hitungTagihan();
    public void cekSyarat(String kode,int lamaMenginap) throws DataTidakValidException{
        if(lamaMenginap<=0){
            throw new DataTidakValidException("[ERROR] Lama Menginap Harus lebih dari 0!!");
        }
        if(!kode.startsWith("HTL")){
            throw new DataTidakValidException("[ERROR] Kode Reservasi harus diawali 'HTL'!!");
        }
    }
    public String getKode(){
        return kode;
    }
    public Tamu getTamu(){
        return tamu;
    }
}
