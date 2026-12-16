package de2;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService1 {
    List<SinhVien> sinhVienList = new ArrayList<>();
    SinhVienService1 service;
    public void chuanbisinhvien(){
        sinhVienList.add(new SinhVien("TH07118","DUC",17,9.3F,4,"PTPM"));
    }
    public boolean suasinhvien(SinhVien sv){
        if(sv.getMasv()==null||sv.getMasv().trim().isEmpty()||sv.getTensv().trim().isEmpty()||
        sv.getTuoi()<0||sv.getKyhoc()<0||sv.getChuyennganh().trim().isEmpty()){
            throw new IllegalArgumentException("cac truong k dc null, tuoi va ky hoc phai >0");
        }
        if(sv.getDiemtrungbinh()<0|| sv.getDiemtrungbinh()>10){
            throw new IllegalArgumentException("diem trung binh phai >0 va <10");

        }
        for(SinhVien sinhVien : sinhVienList){
if(sinhVien.getMasv().equalsIgnoreCase(sv.getMasv())){
    sinhVien.setTensv(sv.getTensv());
    sinhVien.setTuoi(sv.getTuoi());
    sinhVien.setDiemtrungbinh(sv.getDiemtrungbinh());
    sinhVien.setKyhoc(sinhVien.getKyhoc());
    sinhVien.setChuyennganh(sv.getChuyennganh());
    return true;
}
        }
        throw new IllegalArgumentException("khong tim thay ma sv");
    }
}
