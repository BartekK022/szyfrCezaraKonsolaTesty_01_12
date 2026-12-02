import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {

    @Test
    void testSzyfrujKwadratemJezeliPusteSlowo() {
        Assertions.assertEquals("", Szyfr.szyfrujKwadratem(""));
    }
    @Test
    void testSzyfrujKwadratemJezeliPelnyKwadrat() {
        Assertions.assertEquals("ltoa", Szyfr.szyfrujKwadratem("lota"));
    }
//    @Test
//    void testSzyfrujKwadratemJezeliPusteMiejsca() {
//        Assertions.assertEquals("pgmrr_oa_", Szyfr.szyfrujKwadratem("programista"));
//    }
    @Test
    void testSzyfrujGaDeRyPoLuKiJezeliPusteSlowo() {
        Assertions.assertEquals("", Szyfr.szyfrujGaDeRyPoLuKi("", "gaderypoluki"));
    }
    @Test
    void testSzyfrujGaDeRyPoLuKi() {
        Assertions.assertEquals("mbtb", Szyfr.szyfrujGaDeRyPoLuKi("mata", "abcd"));
    }
    @Test
    void testSzyfrujGaDeRyPoLuKiJezeliNieMaLiterZKlucza() {
        Assertions.assertEquals("tratata", Szyfr.szyfrujGaDeRyPoLuKi("tratata", "xyz"));
    }
    @Test
    void testSzyfrujPrzestawieniowoJezeliPusteSlowo() {

        Assertions.assertEquals("", Szyfr.szyfrujPrzestawiajac(""));
    }
    @Test
    void testSzyfrujPrzestawieniowoDlugoscParzysta() {
        Assertions.assertEquals("badc", Szyfr.szyfrujPrzestawiajac("abcd"));
    }
    @Test
    void testSzyfrujPrzestawieniowoDlugoscNieParzysta() {
        Assertions.assertEquals("badce", Szyfr.szyfrujPrzestawiajac("abcde"));
    }

    @Test
     void testSzyfrujCezaremJezeliPusteSlowo() {
        Assertions.assertEquals("", Szyfr.szyfrujCezarem("", 232));
    }
    @Test
    void testSzyfrujCezaremJezeliDanePodstawoweKluczKrotszyOdAlfabetu() {
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem("abc", 3));
    }
    @Test
    void testSzyfrujCezaremJezeliZawijanie() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("xyz", 3));
    }
    @Test
    void testSzyfrujCezaremJezeliOdszyfrowanie() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("def", -3));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczWiekszyNizDlugoscAlfabetu() {
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem("abc", 29));
    }
    @Test
    void testSzyfrujCezaremJezeliSpacja() {
        Assertions.assertEquals("cd ef", Szyfr.szyfrujCezarem("ab cd", 2));
    }
}