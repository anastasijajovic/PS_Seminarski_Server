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
public class AzurirajKlijentaPLSO extends ApstraktnaGenerickaOperacija{
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof PravnoLice)){
            throw new Exception("Sistem ne moze da obrise klijenta");
        }
        Klijent k = (Klijent) param;
        if(k.getIdKlijent() == 0 || k.getBrojSpecifikacijaDoSad() < 0) {
            throw new Exception("GRESKA PRI UNOSU PARAMETARA");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.edit((PravnoLice)param);
    }
}
