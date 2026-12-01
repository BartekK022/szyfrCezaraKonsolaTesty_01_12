public class Szyfr {
    public static String szyfrujCezarem(String slowo, int klucz){
        String zaszyfrowane = "";
        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        String alfabetPrzesuniety = alfabet.substring(klucz) + alfabet.substring(0, klucz);
        for(int i = 0; i < slowo.length(); i++) {
            char literka = slowo.charAt(i);
            int indeks = alfabet.indexOf(literka);
            zaszyfrowane = zaszyfrowane + alfabetPrzesuniety.charAt(indeks);

        }
        return zaszyfrowane;
    }

}
