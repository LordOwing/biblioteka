import java.util.ArrayList;

public class Biblioteka {
    ArrayList<Ksiazka> listaKsiazek;
    ArrayList<Czytelnik> listaCzytelnikow;
    public void dodajKsiazke(Ksiazka k){
        this.listaKsiazek.add(k);
    }
    public void dodajCzytelnika(Czytelnik c){
        this.listaCzytelnikow.add(c);

    }
    public Ksiazka znajdzKsiazke(String tytul){
        for(int i=0; i<this.listaKsiazek.size(); i++){
            if(this.listaKsiazek.get(i).tytul==tytul){
                return  this.listaKsiazek.get(i);
            }
        }
        return null;
    }
    public void wyswietlDostepneKsiazki(){
        for(int i=0; i<this.listaKsiazek.size(); i++){
            System.out.println(this.listaKsiazek.get(i).tytul);
        }
    }
}
