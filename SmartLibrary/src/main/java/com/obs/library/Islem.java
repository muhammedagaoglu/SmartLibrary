package com.obs.library;

public class Islem {
    private int islemNo;
    private int kitapNo;
    private int ogrenciNo;
    private String almaTarihi;
    private String iadeTarihi;

    public Islem() {
    }

    public Islem(int islemNo, int kitapNo, int ogrenciNo, String almaTarihi, String iadeTarihi) {
        this.islemNo = islemNo;
        this.kitapNo = kitapNo;
        this.ogrenciNo = ogrenciNo;
        this.almaTarihi = almaTarihi;
        this.iadeTarihi = iadeTarihi;
    }

    public Islem(int kitapNo, int ogrenciNo, String almaTarihi) {
        this.kitapNo = kitapNo;
        this.ogrenciNo = ogrenciNo;
        this.almaTarihi = almaTarihi;
        this.iadeTarihi = null;
    }

    public int getIslemNo() {
        return islemNo;
    }

    public void setIslemNo(int islemNo) {
        this.islemNo = islemNo;
    }

    public int getKitapNo() {
        return kitapNo;
    }

    public void setKitapNo(int kitapNo) {
        this.kitapNo = kitapNo;
    }

    public int getOgrenciNo() {
        return ogrenciNo;
    }

    public void setOgrenciNo(int ogrenciNo) {
        this.ogrenciNo = ogrenciNo;
    }

    public String getAlmaTarihi() {
        return almaTarihi;
    }

    public void setAlmaTarihi(String almaTarihi) {
        this.almaTarihi = almaTarihi;
    }

    public String getIadeTarihi() {
        return iadeTarihi;
    }

    public void setIadeTarihi(String iadeTarihi) {
        this.iadeTarihi = iadeTarihi;
    }
    
    public String durumGetir() {
        if(iadeTarihi == null) return "Kullanıcıda";
        else return "Teslim Edildi";
    }

    @Override
    public String toString() {
        return "İşlem: " + islemNo + " | KitapNo: " + kitapNo + " | ÖğrNo: " + ogrenciNo + 
               " | Tarih: " + almaTarihi + " | " + durumGetir();
    }
}
