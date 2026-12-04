package Opacko.auticka;

public class Main {
    static void main() {
        Auto[] garaz = {
                new Auto("Audi", 135, 10),
                new Auto("Skodovka", 225, 11),
                new Auto("BMW", 299, 10),
                new Auto("Mercedes", 250, 9),
                new Auto("Toyota", 120, 8.5),
                new Auto("KIA", 105, 9.9),
        };

        vypisAuta(garaz);

        for (int i = 0; i < garaz.length; i++) {
            int indexNejmensiho = najdiNejmensiho(garaz, 0);
            prohod(garaz, 0, indexNejmensiho);
        }
        System.out.println("   ");

        vypisAuta(garaz);

    }

    static void prohod(Auto[] garaz, int x, int y) {
        Auto tmp;

        tmp = garaz[x];
        garaz[x] = garaz[y];
        garaz[y] = tmp;
    }



    private static int najdiNejmensiho(Auto[] garaz, int kdeZacit) {
        int poziceNejmensiho = kdeZacit;

        for (int i = kdeZacit + 1; i < garaz.length; i++) {
            Auto nejmensiZatim = garaz[poziceNejmensiho];
            Auto kandidatNejmensiho = garaz[i];

            if (kandidatNejmensiho.maxRychlost < nejmensiZatim.maxRychlost) {
                poziceNejmensiho = i;
            }
        }

        return poziceNejmensiho;

        /*for (int i = kdeZacit + 1; i<garaz.length; i++) {
            if (garaz[i].maxRychlost < garaz[kdeZacit].maxRychlost) {
                kdeZacit = i;
            }

            return kdeZacit;
            */
    }

    private static void vypisAuta(Auto[] garaz) {
        for (Auto jednoAuto : garaz) {
            System.out.println(jednoAuto);
        }
    }
}

