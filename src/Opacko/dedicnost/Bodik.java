package Opacko.dedicnost;

import static java.lang.Math.sqrt;

public class Bodik {
    private final int x;
    private final int y;

    static void main() {
        int x;
        int y;
    }

    public Bodik(int x, int y) {
        this.x = x;
        this.y = y;        
    }

    public double vzdalenost(Bodik soused) {

        int dx = x - soused.x;
        int dy = y - soused.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public String toString () {
        return "Bodik [x=" + x + ", y=" + y + "]";
    }
}
