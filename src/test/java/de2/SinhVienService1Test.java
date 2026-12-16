package de2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinhVienService1Test {
SinhVienService1 service1;
@BeforeEach
    public void setup(){
    service1 = new SinhVienService1();
    service1.chuanbisinhvien();
}
@Test
    public void testdiemkhonghopleam01(){
    assertThrows(IllegalArgumentException.class,()->service1.suasinhvien(new SinhVien("TH07118","DUC",17,-0.1f,4,"PTPM")));
}
    @Test
    public void testdiemkhonghople101(){
        assertThrows(IllegalArgumentException.class,()->service1.suasinhvien(new SinhVien("TH07118","DUC",17,10.1f,4,"PTPM")));
    }
    @Test
    public void testdiemhople0(){
    assertEquals(true,service1.suasinhvien(new SinhVien("TH07118","DUC",17,0.0f,4,"PTPM")));
    }
    @Test
    public void testdiemhople01(){
        assertEquals(true,service1.suasinhvien(new SinhVien("TH07118","DUC",17,0.1f,4,"PTPM")));
    }
    @Test
    public void testdiemhople99(){
        assertEquals(true,service1.suasinhvien(new SinhVien("TH07118","DUC",17,9.9f,4,"PTPM")));
    }
    @Test
    public void testdiemhople100(){
        assertEquals(true,service1.suasinhvien(new SinhVien("TH07118","DUC",17,10.0f,4,"PTPM")));
    }
    @Test
    public void testmasvnull(){
    assertThrows(IllegalArgumentException.class,()->service1.suasinhvien(new SinhVien("","DUC",17,10.0f,4,"PTPM")));
    }
    @Test
    public void testtennull(){
    assertThrows(IllegalArgumentException.class,()->service1.suasinhvien(new SinhVien("TH07118","",17,10.0f,4,"PTPM")));

    }
    @Test
    public void testchuyennganhnull(){
    assertThrows(IllegalArgumentException.class,()->service1.suasinhvien(new SinhVien("TH07118","DUC",17,10.0f,4,"")));
    }
}