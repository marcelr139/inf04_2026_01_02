abstract class pytanie {
    protected String tresc;
    protected String plikGraficzny;
    protected boolean czyPoprawna;

    public pytanie(String tresc, String plikGraficzny) {
        this.tresc = tresc;
        this.plikGraficzny = plikGraficzny;
        this.czyPoprawna = false;
    }

    public abstract boolean sprawdzOdpowiedz(char odpowiedzUzytkownika);
}

class pytaniezamkniete extends pytanie {
    private String odpA;
    private String odpB;
    private String odpC;
    private char poprawnaOdp;

    public pytaniezamkniete(String tresc, String plikGraficzny, String odpA, String odpB, String odpC, char poprawnaOdp) {
        super(tresc, plikGraficzny);
        this.odpA = odpA;
        this.odpB = odpB;
        this.odpC = odpC;
        this.poprawnaOdp = poprawnaOdp;
    }
    /**
     * **************************************************
     * nazwa metody: sprawdzOdpowiedz
     * opis metody: Sprawdza, czy litera podana przez użytkownika pokrywa się z poprawną
     *              odpowiedzią zapisaną w obiekcie.
     * parametry: odpowiedzUzytkownika - zmienna typu znakowego przechowująca wybór użytkownika.
     * zwracany typ i opis: boolean - wartość true, jeżeli użytkownik wskazał poprawną odpowiedź;
     *                      wartość false w przeciwnym wypadku.
     * **************************************************
     */
    @Override
    public boolean sprawdzOdpowiedz(char odpowiedzUzytkownika) {
        if (odpowiedzUzytkownika == this.poprawnaOdp) {
            this.czyPoprawna = true;
        } else {
            this.czyPoprawna = false;
        }
        return this.czyPoprawna;
    }

    public void wyswietlPytanie() {
        System.out.println("Pytanie: " + this.tresc);
        System.out.println("Plik: " + this.plikGraficzny);
        System.out.println("A: " + this.odpA);
        System.out.println("B: " + this.odpB);
        System.out.println("C: " + this.odpC);
    }
}

public class Main {
    public static void main(String[] args) {
        pytaniezamkniete quiz = new pytaniezamkniete(
                "Jakie jest główne miasto województwa lubuskiego?",
                "mapa.png",
                "Gorzów Wielkopolski",
                "Zielona Góra",
                "Poznań",
                'A'
        );

        quiz.wyswietlPytanie();

        char wyborUzytkownika = 'A';
        System.out.println("\nUżytkownik wybiera odpowiedź: " + wyborUzytkownika);

        boolean wynik = quiz.sprawdzOdpowiedz(wyborUzytkownika);
        if (wynik) {
            System.out.println("Odpowiedź prawidłowa!");
        } else {
            System.out.println("Odpowiedź błędna.");
        }
    }
}