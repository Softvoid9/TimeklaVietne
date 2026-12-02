package pakotne1;
public class VietnesApmekletajs {

    private String vards;
    private String parole;

    public VietnesApmekletajs(String vards, String parole) {
        this.vards = vards;
        this.parole = parole;
    }
    public String dabutVardu() {
        return vards;
    }
    public void lietotVardu(String vards) {
        this.vards = vards;
    }
    public String dabutParoli() {
        return parole;
    }
    public void lietotParoli(String parole) {
        this.parole = parole;
    }
    public boolean parbauditAutorizaciju(String ievaditaisVards, String ievaditaParole) {
        return vards.equals(ievaditaisVards.trim()) &&parole.equals(ievaditaParole.trim());
    }
}
