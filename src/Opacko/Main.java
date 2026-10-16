package Opacko;

public class Main {
    static void main(String[] args) {
        Kniha a = new Kniha("Benedikt","Trenton Lee Stewart", 385,false);
        Kniha b = new Kniha("Vrazda na fare", "Agatha Christie", 215, false);

        System.out.println("Jan si jde vypujcit" + a);
        a.vypujcit();
        System.out.println("Petr si jde vypujcit" + b);
        b.vypujcit();
        System.out.println("Jan jde vratit" + a);
        a.vratit();
    }
}
