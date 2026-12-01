
public class Apmekletajs extends VietnesApmekletajs {

    private String epasts;
    private int apmeklejumuSkaits;

    public Apmekletajs(String vards, String parole, String epasts) {
        super(vards, parole);
        this.epasts = epasts;
        this.apmeklejumuSkaits = 0;
    }

    public String dabutEpasts() {
        return epasts;
    }

    public void lietotEpasts(String epasts) {
        this.epasts = epasts;
    }

    public int dabutApmeklejumuSkaits() {
        return apmeklejumuSkaits;
    }

    public void palielinatApmeklejumus() {
        apmeklejumuSkaits++;
    }
    public String apraksts() {
        return "Vārds: " + dabutVardus() +
               "\nE-pasts: " + epasts +
               "\nApmeklējumu skaits: " + apmeklejumuSkaits;
    }
}