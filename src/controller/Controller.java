/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import domen.FizickoLice;
import domen.Klijent;
import domen.Materijal;
import domen.PravnoLice;
import domen.RS;
import domen.Radnik;
import domen.Smena;
import domen.Specifikacija;
import domen.StavkaSpecifikacije;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import operacija.klijenti.AzurirajKlijentaFLSO;
import operacija.klijenti.AzurirajKlijentaSO;
import operacija.klijenti.AzurirajKlijentaPLSO;
import operacija.klijenti.KreiranjeFizickogLicaSO;
import operacija.klijenti.KreiranjeKlijentaSO;
import operacija.klijenti.KreiranjePravnogLicaSO;
import operacija.klijenti.ObrisiKlijentaSO;
import operacija.login.PrijaviRadnikaSO;
import operacija.klijenti.UcitajKlijentSO;
import operacija.klijenti.UcitajKlijenteSamoSO;
import operacija.materijal.UcitajMaterijaleSO;
import operacija.radnik.UcitajRadnikeSO;
import operacija.smene.UbaciSmenuSO;
import operacija.specifikacija.UbaciSpecifikacijuSO;
import operacija.specifikacija.PretraziSpecifikacijeSO;
import operacija.specifikacija.PromeniSpecifikacijuSO;
import operacija.specifikacija.UcitajSpecifikacijeSO;
/**
 *
 * @author Korisnik
 */
public class Controller {
    private static Controller instance;
    private Controller() {
    }
    public static Controller getInstance() {
        if(instance == null)
            instance = new Controller();
        return instance;
    }
    public Radnik login(Radnik r) throws Exception {
        PrijaviRadnikaSO operacija = new PrijaviRadnikaSO();
        operacija.izvrsi(r, null);
        System.out.println("KLASA CONTROLLER: "+operacija.getR());
        return operacija.getR();
    }
    public List<Klijent> ucitajKlijente() {
        try {
            UcitajKlijentSO operacija = new UcitajKlijentSO();
            Klijent k = new Klijent();
            operacija.izvrsi(null, "");
            System.out.println("KLASA CONTROLLER: " + operacija.getKlijenti());
            return operacija.getKlijenti();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    public static void obrisiKlijenta(Klijent k) throws Exception {
        ObrisiKlijentaSO operacija = new ObrisiKlijentaSO();
        operacija.izvrsi(k, null);
    }
    public Klijent dodajKlijenta(Klijent k) throws Exception {
        KreiranjeKlijentaSO operacija = new KreiranjeKlijentaSO();
        operacija.izvrsi(k, null);
        return k;
    }
    public void dodajFizickoLice(FizickoLice fl) throws Exception {
        KreiranjeFizickogLicaSO operacija = new KreiranjeFizickogLicaSO();
        operacija.izvrsi(fl, fl.getIdKlijent()+"");
    }
    public List<Klijent> vratiKlijente() throws Exception {
        UcitajKlijenteSamoSO operacija = new UcitajKlijenteSamoSO();
        Klijent k = new Klijent();
        operacija.izvrsi(null, "");
        System.out.println("KLASA CONTROLLER: " + operacija.getKlijenti());
        return operacija.getKlijenti();
    }
    public void dodajPravnoLice(PravnoLice pl) throws Exception {
        KreiranjePravnogLicaSO operacija = new KreiranjePravnogLicaSO();
        operacija.izvrsi(pl, pl.getIdKlijent()+"");
    }
    public Klijent azurirajKlijenta(Klijent klijent) throws Exception {
        AzurirajKlijentaSO operacija = new AzurirajKlijentaSO();
        operacija.izvrsi(klijent, "");
        return klijent;
    }
    public void azurirajKlijentaFL(FizickoLice fl1) throws Exception {
        AzurirajKlijentaFLSO operacija = new AzurirajKlijentaFLSO();
        operacija.izvrsi(fl1, null);
    }
    public void azurirajKlijentaPL(PravnoLice pl1) throws Exception {
        AzurirajKlijentaPLSO operacija = new AzurirajKlijentaPLSO();
        operacija.izvrsi(pl1, "");
    }
    public List<Specifikacija> ucitajSpecifikacije() {
        try {
            UcitajSpecifikacijeSO operacija = new UcitajSpecifikacijeSO();
            operacija.izvrsi(null, "");
            System.out.println("KLASA CONTROLLER: " + operacija.getSpec());
            return operacija.getSpec();
        } catch (Exception ex) {
            Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    public List<Radnik> prikaziRadnike() throws Exception {
        UcitajRadnikeSO operacija = new UcitajRadnikeSO();
        operacija.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER prikaziRadnike: "+ operacija.getRadnici());
        return operacija.getRadnici();
    }
    public List<Materijal> ucitajMaterijale() throws Exception {
        UcitajMaterijaleSO operacija = new UcitajMaterijaleSO();
        operacija.izvrsi(null, null);
        System.out.println("KLASA CONTROLLER ucitajMaterijale " + operacija.getMaterijali());
        return operacija.getMaterijali();
    }
    public List<Specifikacija> pretraziSpecifikacije(Specifikacija s) throws Exception {
        PretraziSpecifikacijeSO operacija = new PretraziSpecifikacijeSO();
        operacija.izvrsi(s, null);
        return operacija.getSpecifikacije();
    }
//    public List<StavkaSpecifikacije> ucitajStavke(int idSpec) throws Exception {
//        UcitajStavkeSOperacija operacija = new UcitajStavkeSOperacija();
//        operacija.izvrsi(idSpec, null);
//        return operacija.getStavke();
//
//    }
    public void azurirajSpecifikaciju(Specifikacija spec) throws Exception {
        PromeniSpecifikacijuSO operacija = new PromeniSpecifikacijuSO();
        operacija.izvrsi(spec, null);
    }
    public void kreirajSpecifikaciju(Specifikacija spe) throws Exception {
        UbaciSpecifikacijuSO operacija = new UbaciSpecifikacijuSO();
        operacija.izvrsi(spe, null);
    }
    public void dodajSmenu(Smena smena) throws Exception {
        UbaciSmenuSO operacija = new UbaciSmenuSO();
        operacija.izvrsi(smena, null);
        System.out.println("KLASA CONTROLLER UBACISMENU: "+ smena);
    }
}
