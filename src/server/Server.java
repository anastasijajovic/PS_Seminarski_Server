/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.util.List;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import niti.ObradaKlijentskihZahteva;

/**
 *
 * @author Korisnik
 */
public class Server extends Thread{
    boolean kraj = false;
    ServerSocket serverSoket;
    List<ObradaKlijentskihZahteva> radnici;

    public Server() {
        radnici = new ArrayList<>();
    }

    @Override
    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(9000)) {
            System.out.println("SOKET OTVOREN");
            
            while (true) {
                System.out.println("Cekanje klijenta....");
                Socket socket = serverSocket.accept();
                System.out.println("Klijent se povezao!");
                
                // Kreiraj nit za svakog klijenta
                ObradaKlijentskihZahteva obrada = new ObradaKlijentskihZahteva(socket);
                obrada.start();
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }
}
    
    public void zaustaviServer() {
        System.out.println("SOKET JE ZATVOREN");
        kraj = true;
        try {
            serverSoket.close();
        } catch (IOException ex) {
            ex.printStackTrace();
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
