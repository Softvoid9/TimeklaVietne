package pakotne1;

public class VietnesIeraksts {

	private int numurs;
	private String autors;
	private String virsraksts;
	private String saturs;

	public VietnesIeraksts(int numurs, String autors, String virsraksts, String saturs) {
		this.numurs = numurs;
		this.autors = autors;
		this.virsraksts = virsraksts;
		this.saturs = saturs;
	}
	  public int dabutNumuru() {
	        return numurs;
	    }
	    public void lietotNumuru(int numurs) {
	        this.numurs = numurs;
	    }
	    public String dabutAutoru() {
	        return autors;
	    }
	    public void lietotAutoru(String autors) {
	        this.autors = autors;
	    }
	    public String dabutVirsrakstu() {
	        return virsraksts;
	    }
	    public void lietotVirsrakstu(String virsraksts) {
	        this.virsraksts = virsraksts;
	    }
	    public String dabutSaturu() {
	        return saturs;
	    }
	    public void lietotSaturu(String saturs) {
	        this.saturs = saturs;
	    }
	    public String paraditIerakstu() {
	        return "Publikācijas Nr.: " + numurs +
	               "\nAutors: " + autors +
	               "\nVirsraksts: " + virsraksts +
	               "\nSaturs: " + saturs;
	    }
}
