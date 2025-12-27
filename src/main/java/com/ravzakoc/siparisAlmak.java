package com.ravzakoc;

import java.util.Scanner;


public class siparisAlmak {
     Scanner scanner =new Scanner(System.in);
    public siparisAlmak(){
        System.out.println("Sipariş almak istediğiniz türü seçiniz.");
        System.out.println("1- organizasyon siparişlerini kabul etmek istiyorum ");
        System.out.println("2- Yemek siparişlerini kabul etmek istiyorum");
        System.out.println("3- Yemek ve organizasyon siparişlerini kabul etmek istiyorum. ");
    }
    public void siparisAlmak1(int siparistürü){

        if (siparistürü==1){
            System.out.println("Bu siparişi kabul etmek için organizasyon şirketiniz olması gerekiyor");
            System.out.println("Eğer şirketiniz varsa kayıt yaptırın kayıtlı iseniz giriş yapın lütfen.");
            System.out.println("1-Giriş ekranı");
            System.out.println("2-Kayıt ekranı");
            int ekranseçimi= scanner.nextInt();
            if(ekranseçimi==1){
                GirisEkrani girisEkrani= new GirisEkrani();
                girisEkrani.girisYap();

            }
             else if(ekranseçimi==2){
                OrganizasyonSirketiKayıt organizasyonSirketiKayıt= new OrganizasyonSirketiKayıt();
                organizasyonSirketiKayıt.kayitAl();

             }
            else{
                System.out.println("Yanlış seçim yaptınız");
            }


        } else if (siparistürü==2) {
            System.out.println("Lütfen sipariş kabul etmek için giriş yapın kaydınız yoksa kayıt olun");
            System.out.println("1-Kayıt Ekranı");
            System.out.println("2-Giriş ekranı");
            int ekranseçimi1=scanner.nextInt();

            if (ekranseçimi1==1){
            SiparisVerenKayıt siparisVerenKayıt= new SiparisVerenKayıt();
            siparisVerenKayıt.kayitAl();}

            else if (ekranseçimi1==2) {
            GirisEkrani girisEkrani=new GirisEkrani();
            girisEkrani.girisYap();
            }
            else{
                System.out.println("Yanlış giriş yaptınız");
            }

        } else if (siparistürü==3) {
            System.out.println("Bu siparişi kabul etmek için organizasyon şirketiniz olması gerekiyor");
            System.out.println("Eğer şirketiniz varsa kayıt yaptırın kayıtlı iseniz giriş yapın lütfen.");
            System.out.println("1-Giriş ekranı");
            System.out.println("2-Kayıt ekranı");
            int ekranseçimi= scanner.nextInt();

            if(ekranseçimi==1){
                GirisEkrani girisEkrani= new GirisEkrani();
                girisEkrani.girisYap();

            }
            else if(ekranseçimi==2){
                OrganizasyonSirketiKayıt organizasyonSirketiKayıt= new OrganizasyonSirketiKayıt();
                organizasyonSirketiKayıt.kayitAl();



            }
            else{
                System.out.println("Yanlış seçim yaptınız");
            }

        }
        else {
            System.out.println("Yanlış giriş yaptınız.");
        }
    }


}
