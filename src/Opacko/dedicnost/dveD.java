package Opacko.dedicnost;

public class dveD {
    static void main() {
        Bodik a = new Bodik(3, 7);
        Bodik b = new Bodik(7, 3);

        System.out.println(a);
        System.out.println(b);

        double v = a.vzdalenost(b);
        System.out.println(v);

        Kruh c = new Kruh(6, 2, 10);

        double o = c.obsahKruhu();
        System.out.println( "\n" +
                o);
    }
}
