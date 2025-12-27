package com.ravzakoc;

import java.util.Scanner;

public class SiparisVerenKayıt implements KayıtEkranı {

    private String email;
    private String password;
    private Long tc;
    private String address;

    public String getEmail() {

        return email;
    }

    public void setEmail(String email){

        if (email.length() >= 3
                && email.contains("@")
                && email.contains(".")
                && !email.matches("\\d+")){
        } else {
            System.out.println(" Geçersiz email! (en az 3 karakter, @ ve . içermeli)");
        }
        this.email = email;
    }

    public String getPassword() {

        return password;
    }
    public void setPassword(String password){
        if (password.length() >= 3 && !password.matches("\\d+")) {
        } else {
            System.out.println("Geçersiz şifre! (En az 3 karakter)");
        }

        this.password = password;
    }
    public Long gettc(){
        return tc;
    }

    public void setTc(long tc) {
        // Sayıyı yazıya çevirip karakter sayısını ölçüyoruz
        int basamakSayisi = String.valueOf(tc).length();
        if (basamakSayisi == 6 ) {
        } else {
            System.out.println("Geçersiz TC! (6 haneli ve sadece rakam olmalı)");
        }
        this.tc = tc;
    }
    public String getaddress(){
        return address;
    }

    public void setaddress (String address){
        if (address.length() >= 3 && !address.matches("\\d+")) {
            this.address = address;
        }else {
            System.out.println("Invalid adress write with atleast 3 characters");
            this.address = null;
        }

    }

    @Override
    public void kayitAl() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Email giriniz: ");
            String inputEmail = scanner.nextLine();
            setEmail(inputEmail);
            if (this.email != null) { // Eğer setter başarılı olduysa değişken artık null değildir
                break;// Döngüden şimdi çıkabilirsin
            }
        }


        while (true) {
            System.out.print("Şifre giriniz(Şifreniz en az 3 karakterli olmalıdır): ");
            String password = scanner.nextLine();
            setPassword(password);
            if (this.password != null) { // Eğer setter başarılı olduysa değişken artık null değildir
                break;
            }

        }



        System.out.print("TC Kimlik No giriniz: ");
        long Tc = scanner.nextLong();
        setTc(Tc);


        System.out.println("Adress:  ");
        String adress = scanner.nextLine();
        setaddress(adress);



        SiparisVerenMemory.musteriler.add(this);
        GirisEkrani.girisYap();
    }

}