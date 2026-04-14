import java.util.ArrayList;

public class Czytelnik {
    String imie;
    String nazwisko;
    int id;
    ArrayList<Ksiazka> listaWypozyczonycgKsiazek;
    Czytelnik(String imie,
    String nazwisko,
    int id){
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.id = id;
    }
    public void wypozyczKsiazke(Ksiazka k){
        this.listaWypozyczonycgKsiazek.add(k);
        k.wypozycz();
    }
    public void oddajKsiazke(Ksiazka k){
        this.listaWypozyczonycgKsiazek.remove(k);
        k.zwroc();
    }
    public void wyswietlWypozyczone(){
        for(int i =0; i< this.listaWypozyczonycgKsiazek.size();i++){
            System.out.println(this.listaWypozyczonycgKsiazek.get(i));
        }
    }
}
