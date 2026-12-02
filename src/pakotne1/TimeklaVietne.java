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
	static ArrayList<Apmekletajs> apmekletaji = new ArrayList<>();
    static ArrayList<VietnesIeraksts> ieraksti = new ArrayList<>();
    static final String Fails = "lietotaji.txt";

    public static void main(String[] args) {
        ieladetLietotajus();

        String[] izveles = { "Administrators", "Apmekletajs", "Iziet" };
        boolean strada = true;

        while (strada) {
            String izvele = (String) JOptionPane.showInputDialog(
                    null,
                    "Izvelies, ka velies ienakt",
                    "Timekla Vietne",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    izveles,
                    izveles[0]
            );
            if (izvele == null || izvele.equals("Iziet")) {
                JOptionPane.showMessageDialog(null, "Programma beidzas!");
                strada = false;
            } else if (izvele.equals("Administrators")) {
                adminIenaksana();
            } else if (izvele.equals("Apmekletajs")) {
                apmekletajaIzvele();
            }
        }
    }

    static void adminIenaksana() {
        String vards = JOptionPane.showInputDialog("Ievadi administratora vardu:");
        if (vards == null) return;

        String parole = JOptionPane.showInputDialog("Ievadi administratora paroli:");
        if (parole == null) return;

        Administrators admin = new Administrators("admin", "admin123");

        if (admin.parbauditAutorizaciju(vards, parole)) {
            JOptionPane.showMessageDialog(null, "Sveicinats, administrator!");
            adminIzvelne(admin);
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Nepareizs lietotajvards vai parole!",
                    "Kluda",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    static void adminIzvelne(Administrators administrators) {
        String[] izveles = {
            "Apskatīt apmeklētājus",
            "Dzēst apmeklētāju",
            "Apskatīt visas publikācijas",
            "Dzēst publikāciju",
            "Vietnes statistika",
            "Apskatīt manu profilu",
            "Iziet"
        };
        String izveletaDarbiba;
        do {
            izveletaDarbiba = (String) JOptionPane.showInputDialog(
                    null,
                    "Izvēlies administratora darbību:",
                    "Administratora panelis",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    izveles,
                    izveles[0]
            );
            if (izveletaDarbiba == null) izveletaDarbiba = "Iziet";

            switch (izveletaDarbiba) {
                case "Iziet":
                    break;
                case "Apskatīt apmeklētājus":
                    administrators.palielinatDarbibuSkaitu();
                    if (apmekletaji.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Vietnē nav reģistrētu apmeklētāju!");
                    } else {
                        StringBuilder teksts = new StringBuilder();
                        for (Apmekletajs a : apmekletaji) {
                            teksts.append(a.paraditProfilu()).append("\n\n");
                        }
                        JOptionPane.showMessageDialog(null, teksts.toString());
                    }
                    break;
                case "Dzēst apmeklētāju":
                    administrators.palielinatDarbibuSkaitu();
                    if (apmekletaji.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nav apmeklētāju, ko dzēst!");
                    } else {
                        String[] vardi = new String[apmekletaji.size()];
                        for (int i = 0; i < apmekletaji.size(); i++) {
                            vardi[i] = apmekletaji.get(i).dabutVardu();
                        }
                        String dzestaisVards = (String) JOptionPane.showInputDialog(
                                null,
                                "Izvēlies apmeklētāju, kuru dzēst:",
                                "Apmeklētāju dzēšana",
                                JOptionPane.PLAIN_MESSAGE,
                                null,
                                vardi,
                                vardi[0]
                        );
                        if (dzestaisVards != null) {
                            int apstiprinajums = JOptionPane.showConfirmDialog(
                                    null,
                                    "Vai tiešām vēlies dzēst šo apmeklētāju?",
                                    "Dzēšanas apstiprinājums",
                                    JOptionPane.YES_NO_OPTION
                            );
                            if (apstiprinajums == JOptionPane.YES_OPTION) {
                                apmekletaji.removeIf(a -> a.dabutVardu().equals(dzestaisVards));
                                ieraksti.removeIf(r -> r.dabutAutoru().equals(dzestaisVards));
                                saglabatLietotajus();
                                JOptionPane.showMessageDialog(null, "Apmeklētājs un viņa publikācijas izdzēstas!");
                            }
                        }
                    }
                    break;
                case "Apskatīt visas publikācijas":
                    administrators.palielinatDarbibuSkaitu();
                    if (ieraksti.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Vietnē vēl nav nevienas publikācijas!");
                    } else {
                        StringBuilder teksts = new StringBuilder();
                        for (VietnesIeraksts r : ieraksti) {
                            teksts.append(r.paraditIerakstu()).append("\n\n");
                        }
                        JOptionPane.showMessageDialog(null, teksts.toString());
                    }
                    break;
                case "Dzēst publikāciju":
                    administrators.palielinatDarbibuSkaitu();
                    if (ieraksti.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nav publikāciju, ko dzēst!");
                    } else {
                        String[] izvelesDzest = new String[ieraksti.size()];
                        for (int i = 0; i < ieraksti.size(); i++) {
                            VietnesIeraksts r = ieraksti.get(i);
                            izvelesDzest[i] = r.dabutNumuru() + ". " + r.dabutVirsrakstu() + " (" + r.dabutAutoru() + ")";
                        }
                        String izvele = (String) JOptionPane.showInputDialog(
                                null,
                                "Izvēlies publikāciju, kuru dzēst:",
                                "Publikācijas dzēšana",
                                JOptionPane.PLAIN_MESSAGE,
                                null,
                                izvelesDzest,
                                izvelesDzest[0]
                        );
                        if (izvele != null) {
                            for (int i = 0; i < ieraksti.size(); i++) {
                                VietnesIeraksts r = ieraksti.get(i);
                                String nosaukums = r.dabutNumuru() + ". " + r.dabutVirsrakstu() + " (" + r.dabutAutoru() + ")";
                                if (izvele.equals(nosaukums)) {
                                    String autors = r.dabutAutoru();
                                    ieraksti.remove(i);
                                    for (Apmekletajs a : apmekletaji) {
                                        if (a.dabutVardu().equals(autors)) {
                                            a.lietotPublikacijuSkaitu(Math.max(0, a.dabutPublikacijuSkaitu() - 1));
                                            break;
                                        }
                                    }
                                    JOptionPane.showMessageDialog(null, "Publikācija veiksmīgi izdzēsta!");
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case "Vietnes statistika":
                    administrators.palielinatDarbibuSkaitu();
                    JOptionPane.showMessageDialog(
                            null,
                            "Vietnes statistika:\n\nReģistrētie apmeklētāji: " + apmekletaji.size()
                                    + "\nPublikāciju skaits: " + ieraksti.size()
                    );
                    break;
                case "Apskatīt manu profilu":
                    JOptionPane.showMessageDialog(null, administrators.paraditProfilu());
                    break;
            }
        } while (!izveletaDarbiba.equals("Iziet"));
    }

    static void apmekletajaIzvele() {
        String[] izveles = { "Registreties", "Ieiet", "Atpakal" };
        boolean strada = true;

        while (strada) {
            String izvele = (String) JOptionPane.showInputDialog(
                    null,
                    "Izvelies darbibu:",
                    "Apmekletajs",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    izveles,
                    izveles[0]
            );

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
        if (vards == null) return;

        vards = vards.trim();
        if (vards.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Lietotajvards nevar but tukss!");
            return;
        }

        for (Apmekletajs user : apmekletaji) {
            if (user.dabutVardu().equalsIgnoreCase(vards)) {
                JOptionPane.showMessageDialog(null, "Sads lietotajs jau eksiste!");
                return;
            }
        }

        String parole = JOptionPane.showInputDialog("Izveido paroli:");
        if (parole == null) return;

        parole = parole.trim();
        if (parole.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Parole nevar but tuksa!");
            return;
        }

        Apmekletajs jaunaisLietotajs = new Apmekletajs(vards, parole, "");
        apmekletaji.add(jaunaisLietotajs);
        saglabatLietotajus();

        JOptionPane.showMessageDialog(null, "Registracija veiksmiga!");
    }

    static void apmekletajaIenaksana() {
        String vards = JOptionPane.showInputDialog("Ievadi lietotajvardu:");
        if (vards == null) return;

        String parole = JOptionPane.showInputDialog("Ievadi paroli:");
        if (parole == null) return;

        for (Apmekletajs user : apmekletaji) {
            if (user.parbauditAutorizaciju(vards, parole)) {
                user.palielinatPublikacijuSkaitu();
                JOptionPane.showMessageDialog(null, "Sveiks, " + user.dabutVardu() + "!");
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Nepareizs lietotajvards vai parole!");
    }

    static void saglabatLietotajus() {
        try (BufferedWriter rakstitajs = new BufferedWriter(new FileWriter(Fails))) {
            for (Apmekletajs user : apmekletaji) {
                rakstitajs.write(user.dabutVardu() + "|" + user.dabutParoli());
                rakstitajs.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Kluda saglabajot datus!");
        }
    }

    static void ieladetLietotajus() {
        File fails = new File(Fails);
        if (!fails.exists()) return;

        try (BufferedReader lasitajs = new BufferedReader(new FileReader(fails))) {
            String rinda;
            while ((rinda = lasitajs.readLine()) != null) {
                String[] dati = rinda.split("\\|", -1);
                if (dati.length == 2 && !dati[0].trim().isEmpty() && !dati[1].trim().isEmpty()) {
                    apmekletaji.add(new Apmekletajs(dati[0].trim(), dati[1].trim(), ""));
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Kluda nolasot datus!");
        }
    }
}