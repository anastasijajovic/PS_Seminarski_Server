/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.specifikacija;
import domen.Klijent;
import domen.Specifikacija;
import domen.StavkaSpecifikacije;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;
/**
 *
 * @author Korisnik
 */
public class UbaciSpecifikacijuSO extends ApstraktnaGenerickaOperacija{
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Specifikacija)) {
            throw new Exception("Sistem ne moze da kreira specifikaciju");
        }
        //datum ne moze iz proslosti
        Specifikacija s = (Specifikacija) param;
        if (s.getUkupanIznos() < 0) {
            throw new Exception("Sistem ne moze da kreira specifikaciju");
        }
        if (s.getVremeIzdavanja()!= null) {
            Calendar cal = Calendar.getInstance();
            // Resetujemo vreme na 00:00:00 da bismo poredili samo datume
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
            Date danasBezVremena = cal.getTime();
            if (s.getVremeIzdavanja().before(danasBezVremena)) {
                throw new Exception("Sistem ne moze da kreira specifikaciju (Datum je u proslosti)");
            }
        }
    }
    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Specifikacija s = (Specifikacija) param;
        int idS = broker.addReturnKey(param);
        List<StavkaSpecifikacije> stavke = s.getStavke();
        for (StavkaSpecifikacije ss : stavke) {
            ss.getSpecifikacija().setIdSpecifikacija(idS);
            broker.add(ss);
        }
        // Umesto broker.edit(s.getKlijent());
        Klijent kIzBaze = s.getKlijent();
        // Pravimo "čist" klijent objekat da bismo naterali brokera da gađa tabelu 'klijent'
        Klijent kZaUpdate = new Klijent();
        kZaUpdate.setIdKlijent(kIzBaze.getIdKlijent());
        kZaUpdate.setBrojSpecifikacijaDoSad(kIzBaze.getBrojSpecifikacijaDoSad() + 1);
        broker.edit(kZaUpdate);
    }
}
