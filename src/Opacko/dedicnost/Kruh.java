package Opacko.dedicnost;

public class Kruh {
    private int x;
    int prumer;
    int stred;
    double obsah;
    private int y;

    public Kruh(int x, int y, int prumer) {
        this.x = x;
        this.y = y;
        this.prumer = prumer;
    }

    public void stred(int x, int y) {
        this.x = x;
        this.y = y;
    }
     public double obsahKruhu() {
        int s = prumer *prumer * 1/4;
        return Math.sqrt(s*Math.PI);
    }

         @Override
    public String toString() {
        return "Kruh ( " + x + ", " + y + ", " + prumer + ", " + stred + ")";
         }
}
