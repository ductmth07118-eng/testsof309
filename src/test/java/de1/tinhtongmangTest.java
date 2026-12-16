package de1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class tinhtongmangTest {
    tinhtongmang ttm;
    @BeforeEach
    public void setup(){
        ttm = new tinhtongmang();
    }
    @Test
    public void testmangkhonghoplenull(){
        assertThrows(IllegalArgumentException.class,()->ttm.tinhtongmang(null));
    }
    @Test
    public void testmanghople0(){
        assertEquals(0, ttm.tinhtongmang(new int[]{0}));
    }
    @Test
    public void testmanghople1(){
        assertEquals(1, ttm.tinhtongmang(new int[]{1}));
    }
    @Test
    public void testmanghople999(){
        assertEquals(999, ttm.tinhtongmang(new int[]{999}));
    }
    @Test
    public void testmanghople1000(){
        assertEquals(1000, ttm.tinhtongmang(new int[]{1000}));
    }
    @Test
    public void testmanghonhop(){
        assertEquals(100,ttm.tinhtongmang(new int[]{0+100}));
    }
}