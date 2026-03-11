/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Lab Informatika
 */
public class Tamu {
    private String NIK;
    private String nama;
    private String nomor;
    
    public Tamu(String NIK, String nama,String nomor){
        this.NIK=NIK;
        this.nama=nama;
        this.nomor=nomor;
    }
    
    public String getNIK(){
        return NIK;
    }
    public String getNama(){
        return nama;
    }
    public String getNomor(){
        return nomor;
    }
}
