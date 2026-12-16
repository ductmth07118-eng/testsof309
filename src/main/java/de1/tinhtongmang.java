package de1;

public class tinhtongmang {
    public int tinhtongmang(int[] mang) {
        if (mang == null) {
            throw new IllegalArgumentException("mang k dc null");
        }
        int tong = 0;
        for (int so : mang) {
            if (so >= 1 && so <= 1000) {
                tong = tong + so;

            }

        }
        return tong;
    }
}
