/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.klijenti;

import domen.ApstraktniDomenskiObjekat;
import domen.FizickoLice;
import domen.Klijent;
import domen.PravnoLice;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class UcitajKlijentSO extends ApstraktnaGenerickaOperacija {

    List<Klijent> klijenti;

    @Override
    protected void preduslovi(Object param) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        List<Klijent> sviKlijenti = broker.getAll(new Klijent(), null);
        klijenti = new ArrayList<>();

        for (Klijent k : sviKlijenti) {
            System.out.println("DEBUG: Proveravam klijenta ID: " + k.getIdKlijent());

    FizickoLice f = new FizickoLice();
    f.setIdKlijent(k.getIdKlijent());
    
    // OVO JE KLJUČNO: Ispiši upit koji broker šalje bazi
    String uslovF = f.whereUslov();
    System.out.println("DEBUG: Uslov za fizicko: " + uslovF);

    List<ApstraktniDomenskiObjekat> fizicka = broker.getAll(f, uslovF);
    System.out.println("DEBUG: Pronadjeno fizickih: " + fizicka.size());
            if (!fizicka.isEmpty()) {
                FizickoLice fl = (FizickoLice) fizicka.get(0);
                fl.setBrojSpecifikacijaDoSad(k.getBrojSpecifikacijaDoSad());
                // fl.setIdKlijent(k.getIdKlijent()); // 
                klijenti.add(fl);
                continue;
            }

            // --- PROVERA ZA PRAVNO LICE ---
            PravnoLice p = new PravnoLice();
            p.setIdKlijent(k.getIdKlijent()); // PRVO SETUJEŠ ID!

            List<ApstraktniDomenskiObjekat> pravna = broker.getAll(p, p.whereUslov());

            if (!pravna.isEmpty()) {
                PravnoLice pl = (PravnoLice) pravna.get(0);
                pl.setBrojSpecifikacijaDoSad(k.getBrojSpecifikacijaDoSad());
                klijenti.add(pl);
            }
        }
        System.out.println("SO UcitajKlijente: " + klijenti);
    }

    public List<Klijent> getKlijenti() {
        return klijenti;
    }

    public void setKlijenti(List<Klijent> klijenti) {
        this.klijenti = klijenti;
    }

}
