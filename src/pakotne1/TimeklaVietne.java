package pakotne1;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class TimeklaVietne {
	static ArrayList<Apmekletajs> lietotaji = new ArrayList<>();
	static final String Fails = "lietotaji.txt";

	public static void main(String[] args) {

		ieladetLietotajus();
		
		String[] izveles = { "Administrators", "Apmekletajs", "Iziet" };
		boolean strada = true;

		while (strada) {
			String izvele = (String) JOptionPane.showInputDialog(null, "Izvelies, ka velies ienakt", "Timekla Vietne",
					JOptionPane.PLAIN_MESSAGE, null, izveles, izveles[0]);
			if(izvele==null || izvele.equals("Iziet")){
				JOptionPane.showMessageDialog(null, "Programma beidzas!");
				strada=false;
				
			}else if(izvele.equals("Administrators")){
				adminIenaksana();
			}else if(izvele.equals("Apmekletajs")) {
				apmekletajaIzvele();
			}
		}
		}

	static void adminIenaksana() {

		String vards = JOptionPane.showInputDialog("Ievadi administratora vardu:");

		if (vards == null)
			return;

		String parole = JOptionPane.showInputDialog("Ievadi administratora paroli:");

		if (parole == null)
			return;

		Administrators admin = new Administrators("admin", "admin123");

		if (admin.parbauditAutorizaciju(vards, parole)) {

			JOptionPane.showMessageDialog(null, "Sveicinats, administrator!");

		} else {

			JOptionPane.showMessageDialog(null, "Nepareizs lietotajvards vai parole!", "Kluda",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	static void apmekletajaIzvele() {

		String[] izveles = { "Registreties", "Ieiet", "Atpakal" };

		boolean strada = true;

		while (strada) {

			String izvele = (String) JOptionPane.showInputDialog(null, "Izvelies darbibu:", "Apmekletajs",
					JOptionPane.PLAIN_MESSAGE, null, izveles, izveles[0]);

			if (izvele == null || izvele.equals("Atpakal")) {
				strada = false;

			} else if (izvele.equals("Registreties")) {
				registreties();

			} else if (izvele.equals("Ieiet")) {
				apmekletajaIenaksana();
			}
		}

	}

	static void registreties() {

		String vards = JOptionPane.showInputDialog("Izveido lietotajvardu:");

		if (vards == null)
			return;

		vards = vards.trim();

		if (vards.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Lietotajvards nevar but tukss!");
			return;
		}

		for (Apmekletajs user : lietotaji) {
			if (user.dabutVardus().equalsIgnoreCase(vards)) {
				JOptionPane.showMessageDialog(null, "Sads lietotajs jau eksiste!");
				return;
			}
		}

		String parole = JOptionPane.showInputDialog("Izveido paroli:");

		if (parole == null)
			return;

		parole = parole.trim();

		if (parole.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Parole nevar but tuksa!");
			return;
		}

		Apmekletajs jaunaisLietotajs = new Apmekletajs(vards, parole);

		lietotaji.add(jaunaisLietotajs);

		saglabatLietotajus();

		JOptionPane.showMessageDialog(null, "Registracija veiksmiga!");
	}

	static void apmekletajaIenaksana() {

		String vards = JOptionPane.showInputDialog("Ievadi lietotajvardu:");

		if (vards == null)
			return;

		String parole = JOptionPane.showInputDialog("Ievadi paroli:");

		if (parole == null)
			return;

		for (Apmekletajs user : lietotaji) {

			if (user.parbauditAutorizaciju(vards, parole)) {

				JOptionPane.showMessageDialog(null, "Sveiks, " + user.dabutVardus() + "!");

				return;
			}
		}

		JOptionPane.showMessageDialog(null, "Nepareizs lietotajvards vai parole!");
	}

	static void saglabatLietotajus() {
		try (BufferedWriter rakstitajs = new BufferedWriter(new FileWriter(Fails))) {

			for (Apmekletajs user : lietotaji) {

				rakstitajs.write(user.dabutVardus() + "|" + user.dabutParole());

				rakstitajs.newLine();
			}

		} catch (IOException e) {

			JOptionPane.showMessageDialog(null, "Kluda saglabajot datus!");
		}
	}

	static void ieladetLietotajus() {

		File fails = new File(Fails);

		if (!fails.exists())
			return;

		try (BufferedReader lasitajs = new BufferedReader(new FileReader(fails))) {

			String rinda;

			while ((rinda = lasitajs.readLine()) != null) {

				String[] dati = rinda.split("\\|", -1);

				if (dati.length == 2 && !dati[0].trim().isEmpty() && !dati[1].trim().isEmpty()) {

					lietotaji.add(new Apmekletajs(dati[0], dati[1]));
				}
			}

		} catch (IOException e) {

			JOptionPane.showMessageDialog(null, "Kluda nolasot datus!");
		}
	}
}
