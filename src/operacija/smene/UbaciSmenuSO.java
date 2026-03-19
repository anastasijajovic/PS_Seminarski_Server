/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.smene;

import domen.Smena;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Korisnik
 */
public class UbaciSmenuSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (!(param instanceof Smena)) {
            throw new Exception("Sistem je primio pogrešan objekat.");
        }

        Smena smena = (Smena) param;

        // 1. Provera: Vreme početka mora biti pre vremena završetka
        // Napomena: Ovo važi za smene koje ne prelaze u naredni dan
        if (smena.getVremePocetka().isAfter(smena.getVremeZavrsetka()) || 
            smena.getVremePocetka().equals(smena.getVremeZavrsetka())) {
            throw new Exception("Vreme početka mora biti pre vremena završetka!");
        }

        // 2. Provera: Izračunato trajanje mora odgovarati onome što je poslato
        long stvarnaRazlikaMinuti = java.time.Duration.between(
            smena.getVremePocetka(), 
            smena.getVremeZavrsetka()
        ).toMinutes();

        if (smena.getTrajanjeSmene()!= (int) stvarnaRazlikaMinuti) {
            throw new Exception("Trajanje smene nije pravilno izračunato!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((Smena)param);
    }
    
}
