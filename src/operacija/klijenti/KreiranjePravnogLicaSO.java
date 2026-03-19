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
public class KreiranjePravnogLicaSO extends ApstraktnaGenerickaOperacija{
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Klijent)){
            throw new Exception("Sistem ne moze da kreira klijenta");
        }
        PravnoLice pl = (PravnoLice) param;
        if(pl.getNazivPravnogLica()== null || pl.getNazivPravnogLica().isEmpty() || pl.getNazivPravnogLica().length()<3) {
            throw new Exception("GRESKA NAZIV");
        }
        if(pl.getFaksPravnogLica()== null || pl.getFaksPravnogLica().isEmpty() || pl.getFaksPravnogLica().length()<3) {
            throw new Exception("GRESKA FAX");
        }
        if(pl.getAdresaPravnogLica()== null || pl.getAdresaPravnogLica().isEmpty() || pl.getAdresaPravnogLica().length()<5) {
            throw new Exception("GRESKA ADRESA");
        }
        if(pl.getBrojTelefonaPravnogLica()== null || pl.getBrojTelefonaPravnogLica().isEmpty() || pl.getBrojTelefonaPravnogLica().length()<6) {
            throw new Exception("GRESKA BROJ TELEFONA");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((PravnoLice)param);
    }
    
}
