package com.obs.library;

import java.sql.*;
import java.util.ArrayList;

public class OduncIslemleri {

    public void oduncVer(Islem i) {
        String sorgu = "INSERT INTO odunc_listesi(kitap_no, ogrenci_no, alma_tarihi, iade_tarihi) VALUES(?, ?, ?, ?)";

        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {

            ps.setInt(1, i.getKitapNo());
            ps.setInt(2, i.getOgrenciNo());
            ps.setString(3, i.getAlmaTarihi());
            
            if (i.getIadeTarihi() == null) {
                ps.setNull(4, Types.VARCHAR);
            } else {
                ps.setString(4, i.getIadeTarihi());
            }

            ps.executeUpdate();
            System.out.println("Ödünç verme işlemi tamamlandı.");

        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public boolean kitapMusaitMi(int kitapNo) {
        // Eğer iade_tarihi NULL ise kitap hala birindedir
        String sorgu = "SELECT count(*) FROM odunc_listesi WHERE kitap_no = ? AND iade_tarihi IS NULL";
        
        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
            
            ps.setInt(1, kitapNo);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                // Sayı 0 ise kimse almamış demektir (true döner)
                return rs.getInt(1) == 0;
            }
            
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        // Hata durumunda güvenli taraf (false)
        return false;
    }

    public ArrayList<Islem> tumIslemler() {
        ArrayList<Islem> liste = new ArrayList<>();
        String sorgu = "SELECT * FROM odunc_listesi";

        try (Connection con = Veritabani.baglan();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sorgu)) {

            while (rs.next()) {
                Islem i = new Islem(
                    rs.getInt("islem_no"),
                    rs.getInt("kitap_no"),
                    rs.getInt("ogrenci_no"),
                    rs.getString("alma_tarihi"),
                    rs.getString("iade_tarihi")
                );
                liste.add(i);
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return liste;
    }

    public void iadeAl(int kitapNo, String tarih) {
        String sorgu = "UPDATE odunc_listesi SET iade_tarihi = ? WHERE kitap_no = ? AND iade_tarihi IS NULL";

        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {

            ps.setString(1, tarih);
            ps.setInt(2, kitapNo);

            int sonuc = ps.executeUpdate();
            if (sonuc > 0) {
                System.out.println("İade alındı.");
            } else {
                System.out.println("Bu kitap ödünçte görünmüyor.");
            }

        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    public void sil(int no) {
         String sorgu = "DELETE FROM odunc_listesi WHERE islem_no = ?";
         try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
             ps.setInt(1, no);
             ps.executeUpdate();
         } catch (SQLException e) {
             System.out.println("Hata: " + e.getMessage());
         }
    }
    
    public void guncelle(Islem i) {
        String sorgu = "UPDATE odunc_listesi SET kitap_no=?, ogrenci_no=?, alma_tarihi=?, iade_tarihi=? WHERE islem_no=?";
        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
            ps.setInt(1, i.getKitapNo());
            ps.setInt(2, i.getOgrenciNo());
            ps.setString(3, i.getAlmaTarihi());
            ps.setString(4, i.getIadeTarihi());
            ps.setInt(5, i.getIslemNo());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    
    public Islem bul(int no) {
        String sorgu = "SELECT * FROM odunc_listesi WHERE islem_no = ?";
        Islem i = null;
        try (Connection con = Veritabani.baglan();
             PreparedStatement ps = con.prepareStatement(sorgu)) {
            ps.setInt(1, no);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                i = new Islem(
                    rs.getInt("islem_no"),
                    rs.getInt("kitap_no"),
                    rs.getInt("ogrenci_no"),
                    rs.getString("alma_tarihi"),
                    rs.getString("iade_tarihi")
                );
            }
        } catch (SQLException e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return i;
    }
}
