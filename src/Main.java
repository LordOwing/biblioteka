import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Biblioteka b = new Biblioteka();
        Ksiazka k1 = new Ksiazka("K1", "Organow", 1972);
        Ksiazka k2 = new Ksiazka("K2", "Cosiek", 1952;
        Ksiazka k3 = new Ksiazka("K3", "");
        b.dodajKsiazke(k1);
        b.dodajKsiazke(k2);
        b.dodajKsiazke(k3);
        Czytelnik c1 = new Czytelnik();
        Czytelnik c2 = new Czytelnik();
        int odp = 0;
        Scanner sc = new Scanner(System.in);
        String tyt = "";
        while (odp!=6){
            System.out.println("1. Dodaj książkę\n" +
                    "2. Dodaj czytelnika\n" +
                    "3. Wypożycz książkę\n" +
                    "4. Oddaj książkę\n" +
                    "5. Wyświetl książki\n" +
                    "6. Wyjście\n");
            odp = sc.nextInt();
            switch (odp){
                case 2:
                    System.out.println("Podaj nazwe użytkownika");
                    b.dodajCzytelnika(new Czytelnik());
                case 3:
                    System.out.println("Podaj tytuł książki");
                    c1.wypozyczKsiazke(b.znajdzKsiazke(tyt));
                    break;

            }
        }
    }
}