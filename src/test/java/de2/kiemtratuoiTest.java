package de2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class kiemtratuoiTest {
kiemtratuoi ktt;
        @BeforeEach
    public void setup(){
    ktt = new kiemtratuoi();
        }
        @Test
    public void testtuoikhonghople17(){
            assertThrows(IllegalArgumentException.class,()->ktt.KTTUOI(17));
        }
    @Test
    public void testtuoikhonghople61(){
        assertThrows(IllegalArgumentException.class,()->ktt.KTTUOI(61));
    }
    @Test
    public void testtuoihople18(){
            assertEquals(18,ktt.KTTUOI(18));
    }
    @Test
    public void testtuoihople19(){
        assertEquals(19,ktt.KTTUOI(19));
    }
    @Test
    public void testtuoihople59(){
        assertEquals(59,ktt.KTTUOI(59));
    }
    @Test
    public void testtuoihople60(){
        assertEquals(60,ktt.KTTUOI(60));
    }
}