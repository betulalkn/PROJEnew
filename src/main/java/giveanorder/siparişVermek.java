package giveanorder;

import foodtypes.Normalyemek;
import foodtypes.VeganYemek;
import foodtypes.vejeteryanYemek;
import orderingtypes.SadeceOrganizasyonSiparişiVermek;
import orderingtypes.SadeceYemekSiparişiVermek;

import java.util.Scanner;


public class siparişVermek {

    Scanner scanner= new Scanner(System.in);

    public siparişVermek(){
        System.out.println("Sipariş türünü giriniz.");
        System.out.println("1- organizasyon siparişi vermek istiyorum");
        System.out.println("2- yemek siparişi vermek istiyorum");
        System.out.println("3- yemek ve organizasyon siparişi vermek istiyorum ");
    }
    public void siparişVermek( int sipariştürü){ //overloading

        if (sipariştürü ==1){
            scanner.nextLine();
            System.out.println("İsteğiniz organizasyon siparişi vermek istiyorum olarak kabul edildi.");

            System.out.println("Vermek istediğiniz organizasyon türünü seçiniz.");
            System.out.println("1- Doğum günü");
            System.out.println("2- Konsept parti");
            System.out.println("3- Nişan");
            System.out.println("4-Kına");
            int organizasyontürü= scanner.nextInt();

            if(organizasyontürü==1){
            SadeceOrganizasyonSiparişiVermek dogumgünüsiparişi= new Bithday();
            dogumgünüsiparişi.aksesuarlar();
            dogumgünüsiparişi.numberOfPeople();
            dogumgünüsiparişi.waiterPreference();
            dogumgünüsiparişi.dj();
            dogumgünüsiparişi.tercihler();
            dogumgünüsiparişi.dosyayaYaz();
            }

            if(organizasyontürü==2){

            SadeceOrganizasyonSiparişiVermek konseptPartisiparişi= new KonseptParti();
            konseptPartisiparişi.aksesuarlar();
            konseptPartisiparişi.numberOfPeople();
            konseptPartisiparişi.waiterPreference();
            konseptPartisiparişi.dj();
            konseptPartisiparişi.tercihler();
            konseptPartisiparişi.dosyayaYaz();
            }

            if( organizasyontürü==3){
                SadeceOrganizasyonSiparişiVermek nikahsiparişi= new Nikah();
                nikahsiparişi.aksesuarlar();
                nikahsiparişi.numberOfPeople();
                nikahsiparişi.waiterPreference();
                nikahsiparişi.dj();
                nikahsiparişi.tercihler();
                nikahsiparişi.dosyayaYaz();
            }
            if (organizasyontürü==4) {
                SadeceOrganizasyonSiparişiVermek kınasiparisi = new Kına();
                kınasiparisi.aksesuarlar();
                kınasiparisi.numberOfPeople();
                kınasiparisi.waiterPreference();
                kınasiparisi.dj();
                kınasiparisi.tercihler();
                kınasiparisi.dosyayaYaz();
            }
        }


            if(sipariştürü==2){
                System.out.println("Siparişiniz yemek şiparişi vermek istiyorum olarak alındı.");
                System.out.println("Vermek istediğiniz yemek türünü seçiniz.");
                System.out.println("1-Normal yemek");
                System.out.println("2-Vejeteryan yemek");
                System.out.println("3-Vegan yemek");
                int yemektürü= scanner.nextInt();

                if(yemektürü==1){
                    SadeceYemekSiparişiVermek sadeceYemekSiparişiVermek= new Normalyemek();
                    sadeceYemekSiparişiVermek.yemekadı();
                    sadeceYemekSiparişiVermek.kişisayisi();
                    sadeceYemekSiparişiVermek.icecektercihi();
                    sadeceYemekSiparişiVermek.tatlitercihi();
                    sadeceYemekSiparişiVermek.yemekDosyayaYaz();
                }

                else if (yemektürü==2) {
                    SadeceYemekSiparişiVermek sadeceYemekSiparişiVermek= new vejeteryanYemek();
                    sadeceYemekSiparişiVermek.yemekadı();
                    sadeceYemekSiparişiVermek.kişisayisi();
                    sadeceYemekSiparişiVermek.icecektercihi();
                    sadeceYemekSiparişiVermek.tatlitercihi();
                    sadeceYemekSiparişiVermek.yemekDosyayaYaz();

                } else if (yemektürü==3) {
                    SadeceYemekSiparişiVermek sadeceYemekSiparişiVermek= new VeganYemek();
                    sadeceYemekSiparişiVermek.yemekadı();
                    sadeceYemekSiparişiVermek.kişisayisi();
                    sadeceYemekSiparişiVermek.icecektercihi();
                    sadeceYemekSiparişiVermek.tatlitercihi();
                    sadeceYemekSiparişiVermek.yemekDosyayaYaz();

                }
                else {
                    System.out.println("yanlış tercih yaptınız.");
                }

            }


}
}
