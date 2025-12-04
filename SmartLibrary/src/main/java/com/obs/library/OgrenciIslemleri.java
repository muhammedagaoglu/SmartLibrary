package com.obs.library;

import java.sql.*;
import java.util.ArrayList;

public class OgrenciIslemleri {

    public void kaydet(Ogrenci o) {
        String sorgu = "INSERT INTO ogrenciler(ad_soyad, bolum_adi) VALUES(?, ?)";

        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {

            ps.setString(1, o.getTamAd());
            ps.setString(2, o.getBolumAdi());
            
            ps.executeUpdate();
            System.out.println("Öğrenci kaydedildi.");

        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public ArrayList<Ogrenci> listele() {
        ArrayList<Ogrenci> liste = new ArrayList<>();
        String sorgu = "SELECT * FROM ogrenciler";

        try (Connection con = Veritabani.baglan();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sorgu)) {

            while (rs.next()) {
                Ogrenci o = new Ogrenci(
                    rs.getInt("sira_no"),
                    rs.getString("ad_soyad"),
                    rs.getString("bolum_adi")
                );
                liste.add(o);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return liste;
    }

    public Ogrenci bul(int no) {
        String sorgu = "SELECT * FROM ogrenciler WHERE sira_no = ?";
        Ogrenci o = null;

        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {

            ps.setInt(1, no);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                o = new Ogrenci(
                    rs.getInt("sira_no"),
                    rs.getString("ad_soyad"),
                    rs.getString("bolum_adi")
                );
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return o;
    }
    
    public void sil(int no) {
        String sorgu = "DELETE FROM ogrenciler WHERE sira_no = ?";
        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
            ps.setInt(1, no);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    public void guncelle(Ogrenci o) {
        String sorgu = "UPDATE ogrenciler SET ad_soyad=?, bolum_adi=? WHERE sira_no=?";
        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
            ps.setString(1, o.getTamAd());
            ps.setString(2, o.getBolumAdi());
            ps.setInt(3, o.getSiraNo());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
}
