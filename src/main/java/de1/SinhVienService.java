package de1;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    List<SinhVien> sv = new ArrayList<>();
    SinhVien sv2;
    public void chuanbisinhvien(){
sv.add(new SinhVien("TH07118","Duc",17,9.3f,4,"PTPM"));
    }
    public boolean suasinhvien(SinhVien sv1){
        if(sv1.getMasv() == null || sv1.getMasv().trim().isEmpty()|| sv1.getTen()== null ||sv1.getTen().trim().isEmpty()||
        sv1.getTuoi()<0||sv1.getKyhoc()<0||sv1.getChuyennganh() == null || sv1.getChuyennganh().trim().isEmpty()){
            throw new IllegalArgumentException("cac truong k dc null, tuoi >0, ky hoc >0");
        }
        if(sv1.getDiemtrungbinh()<0 || sv1.getDiemtrungbinh()>10){
            throw new IllegalArgumentException("diem sinh vien phai nam trong khoang 0-10");
        }
        for (SinhVien svv : sv){
if(svv.getMasv().equalsIgnoreCase(sv1.getMasv())){
    svv.setTen(sv1.getTen());
    svv.setTuoi(sv1.getTuoi());
    svv.setDiemtrungbinh(sv1.getDiemtrungbinh());
    svv.setKyhoc(sv1.getKyhoc());
    svv.setChuyennganh(sv1.getChuyennganh());
    return true;
}

        }
        throw new IllegalArgumentException("khong tim thay ma sv");
    }
}
