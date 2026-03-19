/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import controller.Controller;
import domen.FizickoLice;
import domen.Klijent;
import domen.Materijal;
import domen.PravnoLice;
import domen.RS;
import domen.Radnik;
import domen.Smena;
import domen.Specifikacija;
import domen.StavkaSpecifikacije;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Korisnik
 */
public class ObradaKlijentskihZahteva extends Thread {

    Socket socket;
    Posiljalac posiljalac;
    Primalac primalac;
    boolean kraj = false;

    public ObradaKlijentskihZahteva(Socket socket) {
        this.socket = socket;
        posiljalac = new Posiljalac(socket);
        primalac = new Primalac(socket);

    }

    @Override
    public void run() {
        try {
            while (!kraj) {

                Zahtev zahtev = (Zahtev) primalac.primi();
                if (zahtev == null) {
                    System.out.println("Klijent je prekinuo konekciju.");
                    prekini();
                    break;
                }

                Odgovor odgovor = new Odgovor();

                switch (zahtev.getOperacija()) {
                    case LOGIN:
                        Radnik r = (Radnik) zahtev.getParametar();
                        try {
                            r = controller.Controller.getInstance().login(r);
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(r);
                        break;

                    case UCITAJ_KLIJENTE:
                        List<Klijent> klijenti = controller.Controller.getInstance().ucitajKlijente();
                        odgovor.setOdgovor(klijenti);
                        System.out.println("KLASA OKZ klijenti:" + klijenti);
                        break;

                    case OBRISI_KLIJENTA:
                        try {
                        Klijent k = (Klijent) zahtev.getParametar();
                        controller.Controller.obrisiKlijenta(k);
                        odgovor.setOdgovor(null);
                    } catch (SQLException exp) {
                        odgovor.setOdgovor(exp);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;

                    case DODAJ_KLIJENTA:
                        Klijent k = (Klijent) zahtev.getParametar();
                        try {
                            k = controller.Controller.getInstance().dodajKlijenta(k);
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(k);
                        break;

                    case DODAJ_KLIJENTA_FL:
                        FizickoLice fl = (FizickoLice) zahtev.getParametar();
                        try {
                            controller.Controller.getInstance().dodajFizickoLice(fl);
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(fl);
                        break;

                    case VRATI_SVE_KLIJENTE:
                        List<Klijent> klijentiSvi = new ArrayList<>();
                        try {
                            klijentiSvi = controller.Controller.getInstance().vratiKlijente();
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(klijentiSvi);
                        break;

                    case DODAJ_KLIJENTA_PL:
                        PravnoLice pl = (PravnoLice) zahtev.getParametar();
                        try {
                            controller.Controller.getInstance().dodajPravnoLice(pl);
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(pl);
                        break;

                    case AZURIRAJ_KLIJENTA:
                        Klijent klijent = (Klijent) zahtev.getParametar();
                        try {
                            klijent = controller.Controller.getInstance().azurirajKlijenta(klijent);
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(klijent);
                        break;

                    case AZURIRAJ_KLIJENTA_FL:
                        FizickoLice fl1 = (FizickoLice) zahtev.getParametar();
                        try {
                            controller.Controller.getInstance().azurirajKlijentaFL(fl1);
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(fl1);
                        break;

                    case AZURIRAJ_KLIJENTA_PL:
                        PravnoLice pl1 = (PravnoLice) zahtev.getParametar();
                        try {
                            controller.Controller.getInstance().azurirajKlijentaPL(pl1);
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(pl1);
                        break;

                    case UCITAJ_SPECIFIKACIJE:
                        List<Specifikacija> specifikacije = controller.Controller.getInstance().ucitajSpecifikacije();
                        odgovor.setOdgovor(specifikacije);
                        break;

                    case UCITAJ_RADNIKE:
                        List<Radnik> radnici = new ArrayList<>();
                        try {
                            radnici = Controller.getInstance().prikaziRadnike(); // ovde treba iz baze da se ucita -- idem preko kontrolera
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(radnici);
                        break;
                    case UCITAJ_MATERIJALE:
                        List<Materijal> materijali = new ArrayList<>();
                        try {
                            materijali = controller.Controller.getInstance().ucitajMaterijale();
                        } catch (Exception ex) {
                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        odgovor.setOdgovor(materijali);
                        break;
                    case PRETRAZI_SPECIFIKACIJE:
                        Specifikacija s = (Specifikacija) zahtev.getParametar();
                        specifikacije = controller.Controller.getInstance().pretraziSpecifikacije(s);
                        odgovor.setOdgovor(specifikacije);
                        break;
//                    case UCITAJ_STAVKE_SPECIFIKACIJE:
//                        try {
//                            int idSpec = (Integer) zahtev.getParametar();
//                            List<StavkaSpecifikacije> stavke = controller.Controller.getInstance().ucitajStavke(idSpec);
//                            odgovor.setOdgovor(stavke);
//                        } catch (Exception ex) {
//                            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
//                            odgovor.setOdgovor(new ArrayList<StavkaSpecifikacije>());
//                        }
//                        break;
                    case AZURIRAJ_SPECIFIKACIJU:
                        Specifikacija spec = (Specifikacija) zahtev.getParametar();
                        controller.Controller.getInstance().azurirajSpecifikaciju(spec);
                        odgovor.setOdgovor(null);
                        break;
                    case KREIRAJ_SPEFICIKACIJU:
                        Specifikacija spe = (Specifikacija) zahtev.getParametar();
                        controller.Controller.getInstance().kreirajSpecifikaciju(spe);
                        odgovor.setOdgovor(null);
                        break;
                    
                    case UBACI_SMENU:
                       try {
                        Smena smena = (Smena) zahtev.getParametar();
                        Controller.getInstance().dodajSmenu(smena);
                        odgovor.setOdgovor(null); // Signal klijentu da je sve OK
                    } catch (Exception e) {
                        // Pošto ne možemo u setException, šaljemo sam Exception objekat
                        // kroz polje koje je tipa Object
                        odgovor.setOdgovor(e);
                    }
                    break;
                    default:
                        System.out.println("GRESKA TAKVA OPERACIJA NE POSTOJI!");
                        break;
                }
                posiljalac.posalji(odgovor);

            }
        } catch (Exception e) {
            // Proveravamo da li je uzrok SocketException ili je poruka o resetovanju veze
            if (e instanceof java.net.SocketException
                    || e.getMessage() != null && e.getMessage().contains("Connection reset")
                    || e instanceof java.io.EOFException) {

                System.out.println("Klijent se odjavio (Konekcija resetovana).");
                kraj = true; // Prekidamo while petlju
            } else {
                System.err.println("GRESKA: Desio se neočekivan problem u komunikaciji:");
                e.printStackTrace();
            }
        } finally {
            System.out.println("Nit za klijenta je zavrsena.");
            try {
                if (socket != null && !socket.isClosed()) {
                    socket.close();
                }
            } catch (IOException ex) {
                // ignore
            }
        }
    }

    public void prekini() {
        kraj = true;
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        interrupt();
    }

}
