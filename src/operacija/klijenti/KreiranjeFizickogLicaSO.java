/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.klijenti;

import domen.FizickoLice;
import domen.Klijent;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class KreiranjeFizickogLicaSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Klijent)){
            throw new Exception("Sistem ne moze da kreira klijenta");
        }
        FizickoLice fl = (FizickoLice) param;
        if(fl.getImeFizickogLica() == null || fl.getImeFizickogLica().isEmpty() || fl.getImeFizickogLica().length()<3) {
            throw new Exception("GRESKA IME");
        }
        if(fl.getPrezimeFizickogLica()== null || fl.getPrezimeFizickogLica().isEmpty() || fl.getPrezimeFizickogLica().length()<3) {
            throw new Exception("GRESKA PREZIME");
        }
        if(fl.getAdresaFizickogLica()== null || fl.getAdresaFizickogLica().isEmpty() || fl.getAdresaFizickogLica().length()<5) {
            throw new Exception("GRESKA ADRESA");
        }
        if(fl.getBrojTelefonaFizickogLica()== null || fl.getBrojTelefonaFizickogLica().isEmpty() || fl.getBrojTelefonaFizickogLica().length()<6) {
            throw new Exception("GRESKA BROJ TELEFONA");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((FizickoLice)param);
    }
    
}
