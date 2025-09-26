package com.learning;

public class Main {
    public static void main(String[] args) {
        // สร้างกระปุกใบแรก
        PiggyBank porjaiPiggy = new PiggyBank("น้องพอใจ");

        // ดูเงินครั้งแรก
        System.out.println("--- ดูเงินครั้งแรก ---");
        porjaiPiggy.showMoney();

        // หยอดเงิน
        System.out.println("\n--- หยอดเงิน ---");
        porjaiPiggy.addMoney(20);
        porjaiPiggy.addMoney(50);

        // ดูเงินอีกครั้ง
        System.out.println("\n--- ดูเงินอีกครั้ง ---");
        porjaiPiggy.showMoney();
    }
}
