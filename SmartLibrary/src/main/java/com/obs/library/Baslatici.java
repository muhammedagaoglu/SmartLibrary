package com.obs.library;

import java.util.ArrayList;
import java.util.Scanner;

public class Baslatici {
    
    // Yöneticiler
    private static KitapIslemleri kitapYonetimi = new KitapIslemleri();
    private static OgrenciIslemleri ogrenciYonetimi = new OgrenciIslemleri();
    private static OduncIslemleri oduncYonetimi = new OduncIslemleri();
    
    private static Scanner tarayici = new Scanner(System.in);

    public static void main(String[] args) {
        Veritabani.kurulumYap();
        
        System.out.println("=========================================");
        System.out.println("   KÜTÜPHANE VE ÖĞRENCİ TAKİP SİSTEMİ    ");
        System.out.println("=========================================");

        while (true) {
            menuGoster();
            System.out.print("Tercihiniz: ");

            int secim;
            try {
                secim = Integer.parseInt(tarayici.nextLine());
            } catch (Exception e) {
                System.out.println("Lütfen sayı girin.");
                continue;
            }

            if (secim == 0) {
                System.out.println("Program kapatılıyor...");
                break;
            }

            islemYap(secim);
        }
    }
    
    private static void menuGoster() {
        System.out.println("\n[1] Kitap Ekle");
        System.out.println("[2] Kitap Listesi");
        System.out.println("[3] Öğrenci Kaydı");
        System.out.println("[4] Öğrenci Listesi");
        System.out.println("[5] Kitap Ver (Ödünç)");
        System.out.println("[6] İşlem Geçmişi");
        System.out.println("[7] Kitap İade");
        System.out.println("[0] Çıkış");
    }

    private static void islemYap(int secim) {
        switch (secim) {
            case 1:
                kitapEkle();
                break;
            case 2:
                kitaplariGoster();
                break;
            case 3:
                ogrenciEkle();
                break;
            case 4:
                ogrencileriGoster();
                break;
            case 5:
                oduncVer();
                break;
            case 6:
                gecmisiGoster();
                break;
            case 7:
                iadeAl();
                break;
            default:
                System.out.println("Hatalı seçim.");
        }
    }

    private static void kitapEkle() {
        System.out.print("Kitabın Adı: ");
        String ad = tarayici.nextLine();
        
        System.out.print("Yazarı: ");
        String yazar = tarayici.nextLine();
        
        System.out.print("Yıl: ");
        int yil = 0;
        try {
            yil = Integer.parseInt(tarayici.nextLine());
        } catch (Exception e) {
            System.out.println("Yıl sayı olmalı.");
            return;
        }

        Kitap k = new Kitap(ad, yazar, yil);
        kitapYonetimi.kaydet(k);
    }

    private static void kitaplariGoster() {
        ArrayList<Kitap> liste = kitapYonetimi.listele();
        System.out.println("\n--- KİTAPLAR ---");
        for (Kitap k : liste) {
            System.out.println(k);
        }
    }

    private static void ogrenciEkle() {
        System.out.print("Öğrenci Adı Soyadı: ");
        String ad = tarayici.nextLine();
        
        System.out.print("Bölüm: ");
        String bolum = tarayici.nextLine();

        Ogrenci o = new Ogrenci(ad, bolum);
        ogrenciYonetimi.kaydet(o);
    }

    private static void ogrencileriGoster() {
        ArrayList<Ogrenci> liste = ogrenciYonetimi.listele();
        System.out.println("\n--- ÖĞRENCİLER ---");
        for (Ogrenci o : liste) {
            System.out.println(o);
        }
    }

    private static void oduncVer() {
        // Önce kitapları gösterelim
        kitaplariGoster();
        System.out.print("Verilecek Kitap No: ");
        int kNo = 0;
        try {
            kNo = Integer.parseInt(tarayici.nextLine());
        } catch (Exception e) {
            return;
        }

        // Müsaitlik kontrolü (true ise müsait)
        if (!oduncYonetimi.kitapMusaitMi(kNo)) {
            System.out.println("BU KİTAP ŞU AN BAŞKASINDA!");
            return;
        }
        
        // Kitap var mı?
        Kitap k = kitapYonetimi.bul(kNo);
        if (k == null) {
            System.out.println("Böyle bir kitap yok.");
            return;
        }

        ogrencileriGoster();
        System.out.print("Alan Öğrenci No: ");
        int oNo = 0;
        try {
            oNo = Integer.parseInt(tarayici.nextLine());
        } catch (Exception e) {
            return;
        }
        
        Ogrenci o = ogrenciYonetimi.bul(oNo);
        if (o == null) {
            System.out.println("Böyle bir öğrenci yok.");
            return;
        }

        System.out.print("Veriliş Tarihi: ");
        String tarih = tarayici.nextLine();

        Islem yeniIslem = new Islem(kNo, oNo, tarih);
        oduncYonetimi.oduncVer(yeniIslem);
    }

    private static void gecmisiGoster() {
        ArrayList<Islem> liste = oduncYonetimi.tumIslemler();
        System.out.println("\n--- İŞLEM LİSTESİ ---");
        for (Islem i : liste) {
            // Detayları çekelim
            Kitap k = kitapYonetimi.bul(i.getKitapNo());
            Ogrenci o = ogrenciYonetimi.bul(i.getOgrenciNo());
            
            String kAd = (k != null) ? k.getAd() : "?";
            String oAd = (o != null) ? o.getTamAd() : "?";
            
            System.out.println(i + " [" + kAd + " -> " + oAd + "]");
        }
    }

    private static void iadeAl() {
        System.out.print("Gelen Kitap No: ");
        int kNo = 0;
        try {
            kNo = Integer.parseInt(tarayici.nextLine());
        } catch (Exception e) {
            return;
        }

        System.out.print("İade Tarihi: ");
        String tarih = tarayici.nextLine();

        oduncYonetimi.iadeAl(kNo, tarih);
    }
}
