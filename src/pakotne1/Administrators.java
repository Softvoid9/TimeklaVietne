package pakotne1;

public class Administrators extends VietnesApmekletajs {

	 private String amats;
	 private int darbibuSkaits;
	    
	public Administrators(String vards, String parole) {
		super(vards, parole);
		  this.amats = "Vietnes administrators";
	      this.darbibuSkaits = 0;
	}
	 public String dabutAmatu() {
	        return amats;
	    }
	    public void lietotAmatu(String amats) {
	        this.amats = amats;
	    }
	    public int dabutDarbibuSkaitu() {
	        return darbibuSkaits;
	    }
	    public void lietotDarbibuSkaitu(int darbibuSkaits) {
	        this.darbibuSkaits = darbibuSkaits;
	    }
	    public void palielinatDarbibuSkaitu() {
	        darbibuSkaits++;
	    }
	    public String paraditProfilu() {
	        return "Lietotājvārds: " + dabutVardu() +
	               "\nAmats: " + amats +
	               "\nVeikto darbību skaits: " + darbibuSkaits;
	    }

}
