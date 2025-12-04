package com.obs.library;

public class Kitap {
    private int siraNo;
    private String ad;
    private String yazar;
    private int basimYili;

    public Kitap() {
    }

    public Kitap(int siraNo, String ad, String yazar, int basimYili) {
        this.siraNo = siraNo;
        this.ad = ad;
        this.yazar = yazar;
        this.basimYili = basimYili;
    }
    
    public Kitap(String ad, String yazar, int basimYili) {
        this.ad = ad;
        this.yazar = yazar;
        this.basimYili = basimYili;
    }

    public int getSiraNo() {
        return siraNo;
    }

    public void setSiraNo(int siraNo) {
        this.siraNo = siraNo;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getYazar() {
        return yazar;
    }

    public void setYazar(String yazar) {
        this.yazar = yazar;
    }

    public int getBasimYili() {
        return basimYili;
    }

    public void setBasimYili(int basimYili) {
        this.basimYili = basimYili;
    }

    @Override
    public String toString() {
        return "No: " + siraNo + " -> " + ad + " - " + yazar + " (" + basimYili + ")";
    }
}
