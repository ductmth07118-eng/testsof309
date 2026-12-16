package de2;

public class SinhVien {
    private String masv;
    private String tensv;
    private int tuoi;
    private float diemtrungbinh;
    private float kyhoc;
    private String chuyennganh;

    public SinhVien() {
    }

    public SinhVien(String masv, String tensv, int tuoi, float diemtrungbinh, float kyhoc, String chuyennganh) {
        this.masv = masv;
        this.tensv = tensv;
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

    public String getTensv() {
        return tensv;
    }

    public void setTensv(String tensv) {
        this.tensv = tensv;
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

    public float getKyhoc() {
        return kyhoc;
    }

    public void setKyhoc(float kyhoc) {
        this.kyhoc = kyhoc;
    }

    public String getChuyennganh() {
        return chuyennganh;
    }

    public void setChuyennganh(String chuyennganh) {
        this.chuyennganh = chuyennganh;
    }
}
