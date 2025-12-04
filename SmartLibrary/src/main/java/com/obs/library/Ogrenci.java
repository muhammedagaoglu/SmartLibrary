package com.obs.library;

public class Ogrenci {
    private int siraNo;
    private String tamAd;
    private String bolumAdi;

    public Ogrenci() {
    }

    public Ogrenci(int siraNo, String tamAd, String bolumAdi) {
        this.siraNo = siraNo;
        this.tamAd = tamAd;
        this.bolumAdi = bolumAdi;
    }

    public Ogrenci(String tamAd, String bolumAdi) {
        this.tamAd = tamAd;
        this.bolumAdi = bolumAdi;
    }

    public int getSiraNo() {
        return siraNo;
    }

    public void setSiraNo(int siraNo) {
        this.siraNo = siraNo;
    }

    public String getTamAd() {
        return tamAd;
    }

    public void setTamAd(String tamAd) {
        this.tamAd = tamAd;
    }

    public String getBolumAdi() {
        return bolumAdi;
    }

    public void setBolumAdi(String bolumAdi) {
        this.bolumAdi = bolumAdi;
    }

    @Override
    public String toString() {
        return "No: " + siraNo + " -> " + tamAd + " (" + bolumAdi + ")";
    }
}
