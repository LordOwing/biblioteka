public class Ksiazka {
    String tytul;
    String autor;
    int rokWydania;
    boolean czyDostepna=true;
    Ksiazka(String tytul,
    String autor,
    int rokWydania){
        this.tytul = tytul;
        this.autor = autor;
        this.rokWydania = rokWydania;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setRokWydania(int rokWydania) {
        this.rokWydania = rokWydania;
    }

    public void setCzyDostepna(boolean czyDostepna) {
        this.czyDostepna = czyDostepna;
    }

    public void setTytul(String tytul) {
        this.tytul = tytul;
    }

    public int getRokWydania() {
        return rokWydania;
    }

    public String getAutor() {
        return autor;
    }

    public String getTytul() {
        return tytul;
    }
    public boolean getCzyDostepna() {
        return czyDostepna;
    }
    public boolean wypozycz(){
        if(this.czyDostepna==false){
            System.out.println("Ta książka jest już wypożyczona");
            return false;
        }
        this.czyDostepna = false;
        System.out.println("Książka wypożyczona");
        return true;
    }
    public void zwroc(){
        if(this.czyDostepna==true){
            System.out.println("Ta książka nie jest wypożyczona");
            return;
        }
        this.czyDostepna = true;
        System.out.println("Książka zwrócona");
    }

    @Override
    public String toString() {
        return "Ksiazka{" +
                "tytul='" + tytul + '\'' +
                ", autor='" + autor + '\'' +
                ", rokWydania=" + rokWydania +
                ", czyDostepna=" + czyDostepna +
                '}';
    }
}
