public class VietnesApmekletajs {

    private String vards;
    private String parole;

    public VietnesApmekletajs(String vards, String parole) {
        this.vards = vards;
        this.parole = parole;
    }

    public String dabutVardus() {
        return vards;
    }

    public void lietotVards(String vards) {
        this.vards = vards;
    }

    public String dabutParole() {
        return parole;
    }

    public void lietotParole(String parole) {
        this.parole = parole;
    }

    public boolean parbauditAutorizaciju(String ievaditaisVards, String ievaditaParole) {
        return vards.equals(ievaditaisVards.trim()) &&
               parole.equals(ievaditaParole.trim());
    }

    public String apraksts() {
        return "Vārds: " + vards;
    }
}