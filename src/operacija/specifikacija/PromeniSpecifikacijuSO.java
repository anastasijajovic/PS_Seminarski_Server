/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.specifikacija;

import domen.ApstraktniDomenskiObjekat;
import domen.Specifikacija;
import domen.StavkaSpecifikacije;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class PromeniSpecifikacijuSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Specifikacija)) {
            throw new Exception("Sistem ne moze da nadje specifikaciju");
        }
    }

    @Override
protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
    Specifikacija s = (Specifikacija) param;
    
    // 1. Ažuriraj samu specifikaciju (zaglavlje)
    broker.edit(s);
    
    // 2. Pronađi sve stare stavke koristeći logiku iz klase StavkaSpecifikacije
    StavkaSpecifikacije pomocna = new StavkaSpecifikacije();
    pomocna.setSpecifikacija(s); // Postavljamo specifikaciju da bi whereUslov znao šta da vrati
    
    String uslovZaBrisanje = pomocna.joinUslov() + pomocna.whereUslov();
    List<ApstraktniDomenskiObjekat> stareStavke = broker.getAll(new StavkaSpecifikacije(), uslovZaBrisanje);
    
    // 3. Obriši stare stavke
    for (ApstraktniDomenskiObjekat ado : stareStavke) {
        broker.delete(ado);
    }
    
    // 4. Dodaj nove stavke
    List<StavkaSpecifikacije> noveStavke = s.getStavke();
    for (StavkaSpecifikacije ss : noveStavke) {
        ss.setSpecifikacija(s); // Osiguravamo vezu sa roditeljem
        broker.add(ss);
    }
    
    System.out.println("Uspesno izmenjena specifikacija i njene stavke.");
}
    
}
