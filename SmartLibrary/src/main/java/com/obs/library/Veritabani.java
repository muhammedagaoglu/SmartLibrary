package com.obs.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Veritabani {

    // Farklı bir veritabanı dosyası
    private static final String URL = "jdbc:sqlite:data.sqlite";

    public static Connection baglan() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("Bağlantı sorunu: " + e.getMessage());
        }
        return con;
    }

    public static void kurulumYap() {
        // Tablo isimleri tamamen Türkçe
        String sql1 = "CREATE TABLE IF NOT EXISTS kitaplar (\n"
                + " sira_no INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " ad TEXT NOT NULL,\n"
                + " yazar TEXT NOT NULL,\n"
                + " basim_yili INTEGER\n"
                + ");";

        String sql2 = "CREATE TABLE IF NOT EXISTS ogrenciler (\n"
                + " sira_no INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " ad_soyad TEXT NOT NULL,\n"
                + " bolum_adi TEXT NOT NULL\n"
                + ");";

        String sql3 = "CREATE TABLE IF NOT EXISTS odunc_listesi (\n"
                + " islem_no INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " kitap_no INTEGER,\n"
                + " ogrenci_no INTEGER,\n"
                + " alma_tarihi TEXT,\n"
                + " iade_tarihi TEXT,\n"
                + " FOREIGN KEY (kitap_no) REFERENCES kitaplar (sira_no),\n"
                + " FOREIGN KEY (ogrenci_no) REFERENCES ogrenciler (sira_no)\n"
                + ");";

        try (Connection c = baglan();
             Statement s = c.createStatement()) {
            
            s.execute(sql1);
            s.execute(sql2);
            s.execute(sql3);
            
        } catch (SQLException e) {
            System.out.println("Tablo hatası: " + e.getMessage());
        }
    }
}
