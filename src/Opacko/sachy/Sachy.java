package Opacko.sachy;

public class Sachy {
     static void main() {
        Vez[] veze = new Vez[2];
        Kun[] kone = new Kun[2];


        veze[0] = new Vez();
        veze[1] = new Vez();

        veze[0].rada = 1;
        veze[0].sloupec = 'a';

        veze[1].rada = 1;
        veze[1].sloupec = 'h';

        Kun[] kone = new Kun[2];
        kone[0] = new Kun('b', 1);
        kone[1] = new Kun('g', 1);

        Kun[] kone2 ={new Kun('b', 1), new Kun('g', 1)};

        for (int i = 0; i < 2; i++) {
            System.out.println(veze[i]);
            System.out.println(kone[i]);
        }

    }
}
