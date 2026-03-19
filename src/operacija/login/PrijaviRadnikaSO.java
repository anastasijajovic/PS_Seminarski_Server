/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.login;

import domen.Radnik;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class PrijaviRadnikaSO extends ApstraktnaGenerickaOperacija{

    Radnik r;
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Radnik)) {
            throw new Exception("Ime i prezime radnika nisu ispravni");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        List<Radnik> sviRadnici = broker.getAll((Radnik) param, null);
        System.out.println("Klasa PrijaviRadnika SO: " + sviRadnici);
        
        if(sviRadnici.contains((Radnik) param)) {
            for (Radnik radnik : sviRadnici) {
                if(radnik.equals((Radnik)param)) {
                    r = radnik;
                    return;
                }
                
            }
        }else{
            r = null;
        }
    }

    public Radnik getR() {
        return r;
    }
    
}
