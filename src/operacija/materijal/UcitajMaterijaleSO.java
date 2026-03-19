/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.materijal;


import domen.Materijal;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class UcitajMaterijaleSO extends ApstraktnaGenerickaOperacija{

    List<Materijal> materijali = new ArrayList<>();
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        materijali=broker.getAll(new Materijal(), "");
    }

    public List<Materijal> getMaterijali() {
        return materijali;
    }
    
    
    
}
