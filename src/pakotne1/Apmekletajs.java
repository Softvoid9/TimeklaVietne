package pakotne1;

public class Apmekletajs extends VietnesApmekletajs {

    private String epasts;
    private int publikacijuSkaits;

    public Apmekletajs(String vards, String parole, String epasts) {
        super(vards, parole);
        this.epasts = epasts;
        this.publikacijuSkaits = 0;
    }
    public String dabutEpastu() {
        return epasts;
    }
    public void lietotEpastu(String epasts) {
        this.epasts = epasts;
    }
    public int dabutPublikacijuSkaitu() {
        return publikacijuSkaits;
    }
    public void lietotPublikacijuSkaitu(int publikacijuSkaits) {
        this.publikacijuSkaits = publikacijuSkaits;
    }
    public void palielinatPublikacijuSkaitu() {
        publikacijuSkaits++;
    }
    public String paraditProfilu() {
        return "Lietotājvārds: " + dabutVardu() +
               "\nE-pasts: " + epasts +
               "\nIzveidotās publikācijas: " + publikacijuSkaits;
    }
}
