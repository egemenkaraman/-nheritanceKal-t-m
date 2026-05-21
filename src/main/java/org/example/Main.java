package org.example;

public class Main {
    public static void main(String[] args) {

        Yonetici yonetici1 = new Yonetici("egemen karaman",61000,"IT",10);

        yonetici1.calis();
        yonetici1.bilgileriGoster();
        yonetici1.zamYap(2000);
    }
}