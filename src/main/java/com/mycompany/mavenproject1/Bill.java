package com.mycompany.mavenproject1;

public class Bill {
    private int units;

    // 設定用電度數
    public void setUnits(int u) {
        this.units = u;
    }

    // 計算並傳回電費
    public int getFee() {
        if (units <= 120) {
            return units * 2;
        } else if (units <= 330) {
            return 120 * 2 + (units - 120) * 3;
        } else {
            return 120 * 2 + (330 - 120) * 3 + (units - 330) * 4;
        }
    }
}