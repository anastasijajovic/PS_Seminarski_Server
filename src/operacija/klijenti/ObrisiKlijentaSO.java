/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.klijenti;

import domen.FizickoLice;
import domen.Klijent;
import domen.PravnoLice;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class ObrisiKlijentaSO extends ApstraktnaGenerickaOperacija{
    private boolean obrisan = false;
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Klijent)){
            throw new Exception("Sistem ne moze da obrise klijenta");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
         Klijent k = (Klijent) param;

        if(k instanceof FizickoLice){
            broker.delete(k); // fizickolice
        }

        if(k instanceof PravnoLice){
            broker.delete(k); // pravnolice
        }

        broker.delete((Klijent)param); // klijent
        }
    
}
