import java.util.ArrayList;

public class Czytelnik {
    String imie;
    String nazwisko;
    int id;
    ArrayList<Ksiazka> listaWypozyczonycgKsiazek = new ArrayList<Ksiazka>();
    Czytelnik(String imie,
    String nazwisko,
    int id){
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.id = id;
    }
    public void wypozyczKsiazke(Ksiazka k){

        if(k.wypozycz()){
            this.listaWypozyczonycgKsiazek.add(k);
        }

    }
    public void oddajKsiazke(Ksiazka k){

        if(this.listaWypozyczonycgKsiazek.contains(k)){
            this.listaWypozyczonycgKsiazek.remove(k);
            k.zwroc();
        }

    }
    public void wyswietlWypozyczoneKsiazki(){
        for(int i =0; i< this.listaWypozyczonycgKsiazek.size();i++){
            System.out.println(this.listaWypozyczonycgKsiazek.get(i));
        }
    }
}
