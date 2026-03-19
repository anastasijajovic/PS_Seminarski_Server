/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.klijenti;

import domen.Klijent;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class UcitajKlijenteSamoSO extends ApstraktnaGenerickaOperacija{
    List<Klijent> sviKlijenti = new ArrayList<>();
    @Override
    protected void preduslovi(Object param) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        sviKlijenti = broker.getAll(new Klijent(), null);
        System.out.println("SO UcitajKlijenteSAMO: " + sviKlijenti);

    }
    
    public List<Klijent> getKlijenti() {
        return sviKlijenti;
    }

    public void setKlijenti(List<Klijent> sviKlijenti) {
        this.sviKlijenti = sviKlijenti;
    }
}
