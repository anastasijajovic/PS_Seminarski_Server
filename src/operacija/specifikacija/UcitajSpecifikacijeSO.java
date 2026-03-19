/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.specifikacija;

import domen.ApstraktniDomenskiObjekat;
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
public class UcitajSpecifikacijeSO extends ApstraktnaGenerickaOperacija {

    private List<Specifikacija> spec;

    @Override
    protected void preduslovi(Object param) throws Exception {
        // ovde nema posebnih preduslova
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        
        Specifikacija s = (param == null) ? new Specifikacija() : (Specifikacija) param;
        // 1. Koristimo metode iz domenske klase Specifikacija
        // joinUslov() vraća JOIN-ove, a whereUslov() generiše WHERE na osnovu prosleđenih kriterijuma
        String finalniUslov = s.joinUslov() + s.whereUslov();

        System.out.println("SQL filter (Specifikacije): " + finalniUslov);

        // 2. Učitaj specifikacije preko brokera
        // Broker vraća List<ApstraktniDomenskiObjekat>, pa kastujemo u List<Specifikacija>
        List<ApstraktniDomenskiObjekat> listaSpec = broker.getAll(new Specifikacija(), finalniUslov);
        spec = new ArrayList<>(); // Inicijalizujemo listu rezultata

        for (ApstraktniDomenskiObjekat ado : listaSpec) {
            Specifikacija spe = (Specifikacija) ado;

            // 3. Za svaku specifikaciju učitavamo stavke
            StavkaSpecifikacije pomocnaStavka = new StavkaSpecifikacije();
            pomocnaStavka.setSpecifikacija(spe); // Postavljamo spe da bi whereUslov() stavke znao ID

            String uslovStavke = pomocnaStavka.joinUslov() + pomocnaStavka.whereUslov();

            List<ApstraktniDomenskiObjekat> listaStavkiADO = broker.getAll(new StavkaSpecifikacije(), uslovStavke);
            List<StavkaSpecifikacije> stavke = new ArrayList<>();

            for (ApstraktniDomenskiObjekat adoStavka : listaStavkiADO) {
                StavkaSpecifikacije stavka = (StavkaSpecifikacije) adoStavka;

                // Povezujemo stavku sa trenutnom specifikacijom (spe)
                // Ovim izbegavamo kreiranje novog praznog objekta Specifikacije
                stavka.setSpecifikacija(spe);
                stavke.add(stavka);
            }

            // 4. Dodeljujemo listu stavki specifikaciji
            spe.setStavke(stavke);
            spec.add(spe);
        }
    }

    public List<Specifikacija> getSpec() {
        return spec;
    }

    public void setSpec(List<Specifikacija> spec) {
        this.spec = spec;
    }

}
