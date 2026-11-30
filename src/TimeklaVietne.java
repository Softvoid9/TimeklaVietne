import java.util.ArrayList;

import javax.swing.JOptionPane;

public class TimeklaVietne {
	
	static final String Fails = "lietotaji.txt";

	public static void main(String[] args) {

		String[] izveles = { "Administrators", "Apmekletajs", "Iziet" };
		boolean strada = true;

		while (strada) {
			String izvele = (String) JOptionPane.showInputDialog(null, "Izvelies, ka velies ienakt", "Timekla Vietne",
					JOptionPane.PLAIN_MESSAGE, null, izveles, izveles[0]);
			if(izvele==null || izvele.equals("Iziet")){
				JOptionPane.showMessageDialog(null,"Programma beidzas!");
				strada=false;
				
			}else if(izvele.equals("Administrators")){
				//adminIenaksana();
			}else if(izvele.equals("Apmekletajs")) {
				//apmekletajaIzvele();
			}
		}
}
}
