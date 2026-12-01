/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionecondominio;

/**
 *
 * @author bertoli.cristian
 */
public class Appartamento {
    private String nominativoProprietario;
    private int m2;
    private int piano;

    public Appartamento(String nominativoProprietario, int m2, int piano) {
        this.nominativoProprietario = nominativoProprietario;
        this.m2 = m2;
        this.piano = piano;
    }

    public int getPiano() {
        return piano;
    }
    
    
}
