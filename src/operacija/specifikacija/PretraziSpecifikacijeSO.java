/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.specifikacija;

import domen.Specifikacija;
import domen.StavkaSpecifikacije;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class PretraziSpecifikacijeSO extends ApstraktnaGenerickaOperacija {

    private List<Specifikacija> specifikacije;

    public List<Specifikacija> getSpecifikacije() {
        return specifikacije;
    }

    public void setSpecifikacije(List<Specifikacija> specifikacije) {
        this.specifikacije = specifikacije;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Specifikacija s = (Specifikacija) param;

        // 1. Pronađi sve specifikacije na osnovu filtera sa klijenta
        String finalniUslov = s.joinUslov() + s.whereUslov();
        specifikacije = broker.getAll(new Specifikacija(), finalniUslov);

        // 2. Za svaku nađenu specifikaciju popuni njene stavke
        for (Specifikacija spec : specifikacije) {
            // Pravimo pomoćni objekat stavke da bismo iskoristili njenu logiku za upit
            StavkaSpecifikacije pomocnaStavka = new StavkaSpecifikacije();

            // Povezujemo je sa trenutnom specifikacijom da bi whereUslov() znao ID
            pomocnaStavka.setSpecifikacija(spec);

            // 3. Koristimo metode koje već imaš u klasi StavkaSpecifikacije
            String uslovZaStavke = pomocnaStavka.joinUslov() + pomocnaStavka.whereUslov();

            // DEBUG: Da vidiš u konzoli servera šta se dešava
            System.out.println("Učitavam stavke za specifikaciju ID " + spec.getIdSpecifikacija());
            System.out.println("SQL za stavke: " + uslovZaStavke);

            // 4. Broker vuče listu stavki
            List<StavkaSpecifikacije> stavke = broker.getAll(new StavkaSpecifikacije(), uslovZaStavke);

            // 5. Ubacujemo ih u objekat specifikacije
            spec.setStavke(stavke);
        }
    }

}
