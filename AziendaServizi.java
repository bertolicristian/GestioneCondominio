/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionecondominio;
import java.util.Random;
/**
 *
 * @author bertoli.cristian
 */
public class AziendaServizi {
    private String nome;

    public AziendaServizi(String nome) {
        this.nome = nome;
    }
    
    public int puliziaScale(){
        Random r = new Random();
        int costoComplessivo = r.nextInt(500, 1001);
        return costoComplessivo;
    }
    
    public int manutenzioneAscensore(){
        Random r = new Random();
        int costoComplessivo = r.nextInt(1500, 2001);
        return costoComplessivo;
    }
}
