package Opacko;

public class Kniha {
    private String nazev;
    private String autor;
    private int pocetStran;
    private boolean jeVypujcena;
    private String jmenoCtenare;

    public Kniha(String nazev, String autor, int pocetStran, boolean jeVypujcena) {
        this.nazev = nazev;
        this.autor = autor;
        this.pocetStran = pocetStran;
        jmenoCtenare = null;

    }


    public void vypujcit(){
        if (!jeVypujcena) {
            jeVypujcena = true;
            System.out.println("Nezapoměnte vrátit knihu včas.");
        }
            else {
                System.out.println("Litujeme, tato kniha je nyní zapůjčená.");

        }
    }

    public void vratit(){
        if (!jeVypujcena) {
            System.out.println("Tato knížka nebyla vypůjčena. Kde jste ji vzali?");
        } else {
            jeVypujcena = true;
            System.out.println("Dekujeme za vrácení. Přidejte se k VLČR ješte dne.");
        }
    }

    public String toString() {
        return " knihu." +
                " Jmeno: " + nazev +
                ", autor: " + autor +
                ", pocet stran:" +  pocetStran +
                ", je vypujcena: " + jeVypujcena;
    }


    }


