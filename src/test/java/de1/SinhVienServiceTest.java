package de1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
SinhVienService service;
        @BeforeEach
    public void setup(){
    service = new SinhVienService();
    service.chuanbisinhvien();
        }
        @Test
    public void suasinhviendiemam1(){
            assertThrows(IllegalArgumentException.class,()->service.suasinhvien(new SinhVien("TH07118","Duc",17,-1,4,"PTPM")));

        }
    @Test
    public void suasinhviendiemlonhon10(){
        assertThrows(IllegalArgumentException.class,()->service.suasinhvien(new SinhVien("TH07118","Duc",17,10.1f,4,"PTPM")));

    }
@Test
    public void suadiemhople0(){
            assertEquals(true,service.suasinhvien(new SinhVien("TH07118","Duc",17,0,4,"PTPM")));
}
    @Test
    public void suadiemhople0cham1(){
        assertEquals(true,service.suasinhvien(new SinhVien("TH07118","Duc",17,0.1f,4,"PTPM")));
    }
    @Test
    public void suadiemhople9cham9(){
        assertEquals(true,service.suasinhvien(new SinhVien("TH07118","Duc",17,9.9f,4,"PTPM")));
    }
    @Test
    public void suadiemhople10(){
        assertEquals(true,service.suasinhvien(new SinhVien("TH07118","Duc",17,10,4,"PTPM")));
    }
    @Test
    public void manull(){
            assertThrows(IllegalArgumentException.class,()->service.suasinhvien(new SinhVien("","Duc",17,10,4,"PTPM")));

    }
    @Test
    public void tennull(){
            assertThrows(IllegalArgumentException.class,()->service.suasinhvien(new SinhVien("TH07118","",17,10,4,"PTPM")));

    }
    public void chuyennnganhnull(){
            assertThrows(IllegalArgumentException.class,()->service.suasinhvien(new SinhVien("TH07118","Duc",17,10,4,"")));
    }
}