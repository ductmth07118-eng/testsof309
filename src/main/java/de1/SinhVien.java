package de1;

public class SinhVien {
    private String masv;
    private String ten;
    private int tuoi;
    private float diemtrungbinh;
    private int kyhoc;
    private String chuyennganh;

    public SinhVien() {
    }

    public SinhVien(String masv, String ten, int tuoi, float diemtrungbinh, int kyhoc, String chuyennganh) {
        this.masv = masv;
        this.ten = ten;
        this.tuoi = tuoi;
        this.diemtrungbinh = diemtrungbinh;
        this.kyhoc = kyhoc;
        this.chuyennganh = chuyennganh;
    }

    public String getMasv() {
        return masv;
    }

    public void setMasv(String masv) {
        this.masv = masv;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getDiemtrungbinh() {
        return diemtrungbinh;
    }

    public void setDiemtrungbinh(float diemtrungbinh) {
        this.diemtrungbinh = diemtrungbinh;
    }

    public int getKyhoc() {
        return kyhoc;
    }

    public void setKyhoc(int kyhoc) {
        this.kyhoc = kyhoc;
    }

    public String getChuyennganh() {
        return chuyennganh;
    }

    public void setChuyennganh(String chuyennganh) {
        this.chuyennganh = chuyennganh;
    }
}
