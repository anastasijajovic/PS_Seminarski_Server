/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.impl;

import domen.ApstraktniDomenskiObjekat;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import repository.db.DbConnectionFactory;
import repository.db.DbRepository;

/**
 *
 * @author Korisnik
 */
public class DbRepositoryGeneric implements DbRepository<ApstraktniDomenskiObjekat> {

    @Override
    public List<ApstraktniDomenskiObjekat> getAll(ApstraktniDomenskiObjekat param, String uslov) throws Exception {
        
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        String upit = "SELECT * FROM " + param.vratiNazivTabele();
        if (uslov != null) {
            upit += uslov;
        }
        System.out.println(upit);
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement(); // izvrsavanje upita
        ResultSet rs = st.executeQuery(upit);
        lista = param.vratiListu(rs);

        rs.close();
        st.close();
        return lista;

    }

    @Override
    public void add(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "INSERT INTO " + param.vratiNazivTabele() +
                   " (" + param.vratiKoloneZaUbacivanje() + ") " +
                   "VALUES (" + param.vratiVrednostiZaUbacivanje() + ")";
//
        System.out.println(upit);
//
//    Statement st = DbConnectionFactory.getInstance()
//                    .getConnection()
//                    .createStatement(
//                        Statement.RETURN_GENERATED_KEYS); // Vrati ID
//
//    st.executeUpdate(upit, Statement.RETURN_GENERATED_KEYS);
//
//    // Uzmi generisani ID i postavi u objekat
//    ResultSet rs = st.getGeneratedKeys();
//    if(rs.next()) {
//        param.setId(rs.getInt(1));
//    }
//
//    rs.close();
//    st.close();
//        String upit = "INSERT INTO " + param.vratiNazivTabele() + " (" + param.vratiKoloneZaUbacivanje()
//                + ") VALUES ( " + param.vratiVrednostiZaUbacivanje() + ")";
//        System.out.println(upit);
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement(); // vraca br redova
        st.executeUpdate(upit);
        st.close();

    }

    @Override
    public void edit(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "UPDATE " + param.vratiNazivTabele() + " SET " + param.vratiVrednostiZaIzmenu()
                +" WHERE "+param.vratiPrimarniKljuc();
        System.out.println(upit);
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement(); // vraca br redova
        st.executeUpdate(upit);
        st.close();

    }

    @Override
    public void delete(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "DELETE FROM " + param.vratiNazivTabele() + " WHERE " + param.vratiPrimarniKljuc();
        System.out.println(upit);
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement(); // vraca br redova
        st.executeUpdate(upit);
        st.close();

    }

    @Override
    public List<ApstraktniDomenskiObjekat> getAll() {
        List<ApstraktniDomenskiObjekat> lista=new ArrayList<>();
        String upit="SELECT * FROM";
        
        return lista;

    }

    @Override
    public int addReturnKey(ApstraktniDomenskiObjekat param) throws Exception {

        String upit = "INSERT INTO " + param.vratiNazivTabele()
                + " (" + param.vratiKoloneZaUbacivanje()
                + ") VALUES (" + param.vratiVrednostiZaUbacivanje() + ")";
        

        PreparedStatement ps = DbConnectionFactory.getInstance()
                .getConnection()
                .prepareStatement(upit, Statement.RETURN_GENERATED_KEYS); // on vraca id od novog objekta

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        int generatedId = -1;
        if (rs.next()) {
            generatedId = rs.getInt(1);
        }

        rs.close();
        ps.close();

        return generatedId;

    }
    
   
}
