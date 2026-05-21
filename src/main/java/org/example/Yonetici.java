package org.example;

//subclass
public class Yonetici extends Calisan {
    private int sorumlu_kisi;//ekstra özellik

    public Yonetici(String isim, int maaş, String departman, int sorumlu_kisi) {
        super(isim, maaş, departman); //super ana sınıftakini almak için kestirme.
        this.sorumlu_kisi = sorumlu_kisi;
    }

    public void zamYap(int zam_miktari) {
        System.out.println("Çalışanlara " + zam_miktari + " TL Zam Yapıldı.");
    }

    public void bilgileriGoster() { // aynı fonksiyonu kullanma override ana sınıfa gitmez önce kendindekini kullanır.Farklı bir değer eklenebilir.
       /*
        System.out.println("isim:" + getIsim());
        System.out.println("Maaş:" + getMaas());
        System.out.println("Departman:" + getDepartman());
        */
        //üsttekini yazzmak yerine alttakini yazarsakda olur alta eklediğimiz ekstra eklenmiş olur.
        super.bilgileriGoster();

        System.out.println("Sorumlu Kişi Sayısı:"+this.sorumlu_kisi);
    }
}
