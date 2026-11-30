
public class VietnesApmekletajs {
	private String vards;
	private String parole;

	public VietnesApmekletajs(String vards, String parole) {
		this.vards = vards;
		this.parole = parole;
	}

	public String getVardus() {
		return vards;
	}

	public String getParole() {
		return parole;
	}

	public boolean parbauditAutorizaciju(String ievaditaisVards, String ievaditaParole) {
		 return vards.equals(ievaditaisVards.trim()) &&
	               parole.equals(ievaditaParole.trim());
	}
}
