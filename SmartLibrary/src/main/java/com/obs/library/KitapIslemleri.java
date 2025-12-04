package com.obs.library;

import java.sql.*;
import java.util.ArrayList;

public class KitapIslemleri {

    public void kaydet(Kitap k) {
        String sorgu = "INSERT INTO kitaplar(ad, yazar, basim_yili) VALUES(?, ?, ?)";

        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
            
            ps.setString(1, k.getAd());
            ps.setString(2, k.getYazar());
            ps.setInt(3, k.getBasimYili());
            
            ps.executeUpdate();
            System.out.println("Kitap sisteme eklendi.");
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public ArrayList<Kitap> listele() {
        ArrayList<Kitap> liste = new ArrayList<>();
        String sorgu = "SELECT * FROM kitaplar";

        try (Connection con = Veritabani.baglan();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sorgu)) {

            while (rs.next()) {
                Kitap k = new Kitap(
                    rs.getInt("sira_no"),
                    rs.getString("ad"),
                    rs.getString("yazar"),
                    rs.getInt("basim_yili")
                );
                liste.add(k);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return liste;
    }

    public Kitap bul(int no) {
        String sorgu = "SELECT * FROM kitaplar WHERE sira_no = ?";
        Kitap k = null;

        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
             
            ps.setInt(1, no);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                k = new Kitap(
                    rs.getInt("sira_no"),
                    rs.getString("ad"),
                    rs.getString("yazar"),
                    rs.getInt("basim_yili")
                );
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return k;
    }
    
    public void sil(int no) {
        String sorgu = "DELETE FROM kitaplar WHERE sira_no = ?";
        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
            ps.setInt(1, no);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    public void guncelle(Kitap k) {
        String sorgu = "UPDATE kitaplar SET ad=?, yazar=?, basim_yili=? WHERE sira_no=?";
        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
            ps.setString(1, k.getAd());
            ps.setString(2, k.getYazar());
            ps.setInt(3, k.getBasimYili());
            ps.setInt(4, k.getSiraNo());
            ps.executeUpdate();
        } catch (SQLException e) {
             System.out.println("Hata: " + e.getMessage());
        }
    }
}
