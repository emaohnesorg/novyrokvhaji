package Opacko.fungujuz;

import lombok.AllArgsConstructor;
import  lombok.ToString;

@ToString
@AllArgsConstructor
public class Clovek {
    String jmeno;
    String prijmeni;
    public int vek;

    public Clovek(String jmeno) {
        this.jmeno = jmeno;
        this.prijmeni = jmeno;
        this.vek = 0;
    }

    public String toString() {
        return "Jméno: " + jmeno + ", příjmení: " + prijmeni + ", vek: " + vek;
    }
}
