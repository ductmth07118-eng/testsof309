package de2;

public class kiemtratuoi {
    public int KTTUOI(int tuoi){
 if(tuoi<18|| tuoi >60){
     throw new IllegalArgumentException("tuoi phai >18 va <60");
 }
 return tuoi;
    }
}
