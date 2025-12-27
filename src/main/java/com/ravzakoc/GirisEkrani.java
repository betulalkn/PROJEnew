package com.ravzakoc;

import java.util.Scanner;

public class GirisEkrani {
    public static String email;

    public  static void girisYap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Şifre: ");
        String sifre = sc.nextLine();

        // Önce sipariş verenleri kontrol et
        for (SiparisVerenKayıt sv : SiparisVerenMemory.musteriler) {
            if (sv.getEmail().equals(email) && sv.getPassword().equals(sifre)) {
                System.out.println(" Müşteri girişi başarılı");
                return;
            }
        }

        // Sonra sipariş alanları kontrol et
        for (SiparisAlanKayıt sa : SiparisAlanMemory.organizasyonlar) {
            if (sa.getEmail().equals(email) && sa.getPassword().equals(sifre)) {
                System.out.println("Organizasyon girişi başarılı");
                return;
            }
        }

        // Sonra sipariş alanları kontrol et
        for (OrganizasyonSirketiKayıt OK : OrganizasyonSirketiMemory.sirket) {
            if (OK.getSirketemail().equals(email) && OK.getPassword().equals(sifre)) {
                System.out.println("Organizasyon girişi başarılı");
                return;
            }
        }



        System.out.println(" Email veya şifre hatalı");
    }
}
