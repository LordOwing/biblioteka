import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int id=1;
        Biblioteka b = new Biblioteka();
        Ksiazka k1 = new Ksiazka("K1", "Organow", 1972);
        Ksiazka k2 = new Ksiazka("K2", "Cosiek", 1952);
        Ksiazka k3 = new Ksiazka("K3", "Ktosiek",1973);
        b.dodajKsiazke(k1);
        b.dodajKsiazke(k2);
        b.dodajKsiazke(k3);
        Czytelnik c1 = new Czytelnik("Janek","Dzbanek", id);
        id++;
        Czytelnik c2 = new Czytelnik("Tomek", "Atomek",id);
        id++;
        b.dodajCzytelnika(c1);
        b.dodajCzytelnika(c2);
        int odp = 0;
        Scanner sc = new Scanner(System.in);
        String tyt = "";
        while (true){
            System.out.println("1. Dodaj książkę\n" +
                    "2. Dodaj czytelnika\n" +
                    "3. Wypożycz książkę\n" +
                    "4. Oddaj książkę\n" +
                    "5. Wyświetl książki\n" +
                    "6. Wyjście\n");
            odp = sc.nextInt();
            switch (odp){
                case 1:
                    System.out.println("Podaj tytuł nowej książki");
                    tyt = sc.next();
                    b.dodajKsiazke(new Ksiazka(tyt, "Ktosiek",1990));
                    break;
                case 2:
                    System.out.println("Podaj nazwe użytkownika");
                    tyt = sc.next();
                    b.dodajCzytelnika(new Czytelnik(tyt, "Ktosiek",id));
                    id++;
                    break;
                case 3:
                    System.out.println("Podaj tytuł książki");
                    tyt = sc.next();
                    Ksiazka kw = b.znajdzKsiazke(tyt);
                    if(kw!=null){
                        c1.wypozyczKsiazke(kw);

                        break;
                    }
                    System.out.println("Taka książka nie istnieje");
                    break;
                case 4:
                    System.out.println("Podaj tytuł książki");
                    tyt = sc.next();
                    Ksiazka kz = b.znajdzKsiazke(tyt);
                    if(kz!=null){
                        c1.oddajKsiazke(kz);

                        break;
                    }
                    System.out.println("Taka książka nie istnieje");
                    break;
                case 5:
                    System.out.println("Książki w bibliotece: ");
                    b.wyswietlDostepneKsiazki();
                    System.out.println("Książki wypożyczone: ");
                    c1.wyswietlWypozyczoneKsiazki();
                    break;
                case 6:
                    return;

                default:
                    System.out.println("Nie wybrałeś prawidłowej opcji na menu");



            }
            System.out.println();
        }
    }
}