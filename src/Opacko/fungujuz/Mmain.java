import Opacko.fungujuz.Clovek;
import Opacko.fungujuz.Zamestnanec;

void main() {
    Clovek[] arr = {


            new Clovek("Karel", "Novak", 5),
            new Clovek("Marie", "Plaskova", 54),
            new Clovek("Viol", "Tabulkova", 23),
            new Clovek("OLga", "Ivanov", 30),
            new Clovek("Filip", "Vietnamec", 50),
            new Clovek("Tony", "Vietnamec", 50),
            new Clovek("Kim", "Kardashin", 123),
            new Clovek("Kaja", "Medová", 20),
            new Clovek("Josif", "Lenin", 200),

    };

    System.out.println("Vstup:");


    boolean potreba = true;

    while (potreba == true) {
        potreba = false;
        for (int j = 0; j < arr.length - 1; j++) {
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i].vek > arr[i + 1].vek) {
                    prohod(arr, i, +1);
                    potreba = true;


                }
            }

        }
    }

    vypis(arr);
}

static void prohod(Clovek[] arr, int x, int y) {
    Clovek tmp;

    tmp = arr[x];
    arr[x] = arr[y];
    arr[y] = tmp;
}

static void vypis(Clovek[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
        System.out.println(arr[i].vek);
    }
}


