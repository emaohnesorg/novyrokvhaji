package Opacko.sachy;

public class Kun {

        int rada;
        char sloupec;

    public Kun(char sloupec, int rada) {
        this.sloupec = sloupec;
        this.rada = rada;
    }

    public String tostring(){
            return "K" + sloupec + " " + rada;
        }

}
