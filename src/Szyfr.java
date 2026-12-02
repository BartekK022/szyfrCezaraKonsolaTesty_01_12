public class Szyfr {

    public static String szyfrujKwadratem(String slowo) {
        String zaszyfrowane = "";
        if(slowo == null || slowo.isEmpty()){
            return zaszyfrowane;
        }
        int n = (int) Math.ceil(Math.sqrt(slowo.length()));
        char wypelnienie = '_';
        for(int i = 0; i < n; i++){
            for(int wiersz = 0; wiersz < n; wiersz++) {
                int indeks = wiersz * n + i;
                if(indeks < slowo.length()) {
                    zaszyfrowane = zaszyfrowane + slowo.charAt(indeks);
                } else {
                    zaszyfrowane = zaszyfrowane + wypelnienie;
                }
            }
        }
        //szyfrowannie kwadratem, np. slowo lota,  sie dzieli na dwie czesci, czyli
        //lo na górze i ta na dole i sie odczytuje je: ltoa. A słowo program sie dzieli
        //na pro|gra|m__ i sie odczytuje: pgmrr_oa_
        return zaszyfrowane;
    }

    public static String szyfrujGaDeRyPoLuKi(String slowo, String klucz) {
        String zaszyfrowane = "";
        //klucz = "gaderypoluki";
        for (int i = 0; i < slowo.length(); i++) {
            char literka = slowo.charAt(i);
            if(literka == ' ') {
                zaszyfrowane = zaszyfrowane + ' ';
            } else {
                int indeks = klucz.indexOf(literka);
                if(indeks != -1) {
                    if(indeks % 2 == 0){
                        zaszyfrowane = zaszyfrowane + klucz.charAt(indeks + 1);
                    } else {
                        zaszyfrowane = zaszyfrowane + klucz.charAt(indeks - 1);
                    }
                } else {
                    zaszyfrowane = zaszyfrowane + literka;
                }
            }
        }

        return zaszyfrowane;
    }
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
