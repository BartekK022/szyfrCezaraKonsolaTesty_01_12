public class Szyfr {

    public static String szyfrujPrzestawiajac(String slowo) {
        String zaszyfrowane = "";
        for(int i = 0; i < slowo.length()-1; i = i + 2) {
            zaszyfrowane = zaszyfrowane + slowo.charAt(i + 1) + slowo.charAt(i);
        }
        if(slowo.length()%2 != 0) {
            zaszyfrowane = zaszyfrowane + slowo.charAt(slowo.length()-1);
        }
        return zaszyfrowane;
    }
    public static String szyfrujCezarem(String slowo, int klucz){
        String zaszyfrowane = "";
        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        String alfabetPrzesuniety;
        if(klucz < 0) {
            klucz = - klucz;
            klucz = klucz % 26;
            alfabetPrzesuniety = alfabet.substring(alfabet.length()-klucz)
                    +alfabet.substring(0, alfabet.length()-klucz);
        } else {
            klucz = klucz % 26;
            alfabetPrzesuniety = alfabet.substring(klucz) + alfabet.substring(0, klucz);
        }

        for(int i = 0; i < slowo.length(); i++) {
            char literka = slowo.charAt(i);
            if(literka == ' ') {
                zaszyfrowane = zaszyfrowane + ' ';
            } else {
                int indeks = alfabet.indexOf(literka);
                zaszyfrowane = zaszyfrowane + alfabetPrzesuniety.charAt(indeks);
            }
            int indeks = alfabet.indexOf(literka);
            //zaszyfrowane = zaszyfrowane + alfabetPrzesuniety.charAt(indeks);

        }
        return zaszyfrowane;
    }

}
