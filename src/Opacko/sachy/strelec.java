package Opacko.sachy;

public class strelec {
    int rada;
    char sloupec;

    public strelec(int rada, char sloupec) {
        this.rada = rada;
        this.sloupec = sloupec;
    }

    public String toString() {
        return "D" + this.rada + " " + this.sloupec;
    }
}
