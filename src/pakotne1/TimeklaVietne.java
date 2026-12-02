package pakotne1;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class TimeklaVietne {
	static int nakamaisIerakstaNumurs = 1;
    public static void main(String[] args) {
        ArrayList<Apmekletajs> apmekletaji = new ArrayList<>();
        ArrayList<VietnesIeraksts> ieraksti = new ArrayList<>();
        Administrators administrators = new Administrators("admin", "1234");
        String[] izveles = {"Pieslēgties","Reģistrēties","Administratora pieslēgšanās","Par vietni","Iziet"};
        String izvelne;
        do {
            izvelne = (String) JOptionPane.showInputDialog(null,"Laipni lūgti mūsu tīmekļa vietnē!\nIzvēlies darbību:","Tīmekļa vietne",JOptionPane.PLAIN_MESSAGE,null,izveles,izveles[0]);
            if (izvelne == null) izvelne = "Iziet";
            switch (izvelne) {
                case "Reģistrēties":
                	String vards1 = JOptionPane.showInputDialog("Izvēlies lietotājvārdu:");
                if (vards1 != null && !vards1.trim().isEmpty() && !vards1.trim().equalsIgnoreCase("admin")) {
                    boolean vardsJauIr = false;
                    for (int i = 0; i < apmekletaji.size(); i++) if (apmekletaji.get(i).dabutVardu().equalsIgnoreCase(vards1.trim())) vardsJauIr = true;
                    if (vardsJauIr) JOptionPane.showMessageDialog(null,"Šāds lietotājvārds jau eksistē!");
                    else {
                        String parole = JOptionPane.showInputDialog("Izveido paroli (vismaz 4 simboli):");
                        if (parole != null && parole.trim().length() >= 4) {
                            String epasts = JOptionPane.showInputDialog("Ievadi e-pastu:");
                            if (epasts != null && epasts.contains("@") && epasts.contains(".")) { Apmekletajs jauns = new Apmekletajs(vards1.trim(), parole.trim(), epasts.trim()); apmekletaji.add(jauns); JOptionPane.showMessageDialog(null,"Reģistrācija veiksmīga!\nTagad vari pieslēgties."); }
                            else if (epasts != null) JOptionPane.showMessageDialog(null,"Nepareizi ievadīts e-pasts!");
                        } else if (parole != null) JOptionPane.showMessageDialog(null,"Parolei jābūt vismaz 4 simbolus garai!");
                    }
                } else if (vards1 != null) JOptionPane.showMessageDialog(null,"Ievadi derīgu lietotājvārdu!");
             break;
                case "Pieslēgties":
                    String vards = JOptionPane.showInputDialog("Ievadi lietotājvārdu:");
                    if (vards != null && !vards.trim().isEmpty()) {
                        String parole = JOptionPane.showInputDialog("Ievadi paroli:");
                        if (parole != null && !parole.trim().isEmpty()) {
                            Apmekletajs atrastais = null;
                            for (int i = 0; i < apmekletaji.size(); i++) if (apmekletaji.get(i).parbauditAutorizaciju(vards, parole)) atrastais = apmekletaji.get(i);
                            if (atrastais != null) { JOptionPane.showMessageDialog(null,"Veiksmīgi pieslēdzies!"); apmekletajaIzvele(atrastais, apmekletaji, ieraksti); }
                            else JOptionPane.showMessageDialog(null,"Nepareizs lietotājvārds vai parole!");
                        }
                    }
                    break;
                case "Administratora pieslēgšanās":
                    String adminVards = JOptionPane.showInputDialog("Ievadi administratora lietotājvārdu:");
                    if (adminVards != null && !adminVards.trim().isEmpty()) {
                        String adminParole = JOptionPane.showInputDialog("Ievadi administratora paroli:");
                        if (adminParole != null && !adminParole.trim().isEmpty()) {
                            if (administrators.parbauditAutorizaciju(adminVards, adminParole)) { JOptionPane.showMessageDialog(null,"Veiksmīgi pieslēdzies kā administrators!"); administratoraIzvele(administrators, apmekletaji, ieraksti); }
                            else JOptionPane.showMessageDialog(null,"Nepareizs administratora lietotājvārds vai parole!");
                        }
                    }
                    break;
                case "Par vietni": JOptionPane.showMessageDialog(null,"Tīmekļa vietne lietotājiem!\n\nŠeit vari izveidot savu kontu, publicēt ierakstus,\napskatīt citu lietotāju publikācijas un pārvaldīt savu profilu."); break;
            }
        } while (!izvelne.equals("Iziet"));
    }
    public static void apmekletajaIzvele(Apmekletajs apmekletajs, ArrayList<Apmekletajs> apmekletaji, ArrayList<VietnesIeraksts> ieraksti) {
        String[] izveles = {"Izveidot publikāciju","Apskatīt visas publikācijas","Apskatīt savas publikācijas","Dzēst savu publikāciju","Apskatīt savu profilu","Mainīt e-pastu","Iziet no profila"};
        String izveletaDarbiba;
        do {
            izveletaDarbiba = (String) JOptionPane.showInputDialog(null,"Sveiks, " + apmekletajs.dabutVardu() + "!\nIzvēlies darbību:","Apmeklētāja izvēlne",JOptionPane.PLAIN_MESSAGE,null,izveles,izveles[0]);
            if (izveletaDarbiba == null) izveletaDarbiba = "Iziet no profila";
            switch (izveletaDarbiba) {
                case "Izveidot publikāciju":
                    String virsraksts = JOptionPane.showInputDialog("Ievadi publikācijas virsrakstu:");
                    if (virsraksts != null && !virsraksts.trim().isEmpty()) {
                        String saturs = JOptionPane.showInputDialog("Ievadi publikācijas saturu:");
                        if (saturs != null && !saturs.trim().isEmpty()) {
                            VietnesIeraksts jauns = new VietnesIeraksts(nakamaisIerakstaNumurs, apmekletajs.dabutVardu(), virsraksts.trim(), saturs.trim());
                            ieraksti.add(jauns); nakamaisIerakstaNumurs++; apmekletajs.palielinatPublikacijuSkaitu();
                            JOptionPane.showMessageDialog(null,"Publikācija veiksmīgi pievienota!");
                        } else if (saturs != null) JOptionPane.showMessageDialog(null,"Publikācijas saturs nevar būt tukšs!");
                    } else if (virsraksts != null) JOptionPane.showMessageDialog(null,"Virsraksts nevar būt tukšs!");
                    break;
                case "Apskatīt visas publikācijas":
                    if (ieraksti.size() == 0) JOptionPane.showMessageDialog(null,"Vietnē vēl nav nevienas publikācijas!");
                    else {
                        String teksts = "";
                        for (int i = 0; i < ieraksti.size(); i++) teksts += ieraksti.get(i).paraditIerakstu() + "\n\n";
                        JOptionPane.showMessageDialog(null,teksts);
                    }
                    break;
                case "Apskatīt savas publikācijas":
                    String teksts = "";
                    for (int i = 0; i < ieraksti.size(); i++) if (ieraksti.get(i).dabutAutoru().equals(apmekletajs.dabutVardu())) teksts += ieraksti.get(i).paraditIerakstu() + "\n\n";
                    if (teksts.equals("")) JOptionPane.showMessageDialog(null,"Tev vēl nav nevienas publikācijas!");
                    else JOptionPane.showMessageDialog(null,teksts);
                    break;
                case "Dzēst savu publikāciju":
                    ArrayList<VietnesIeraksts> manasPublikacijas = new ArrayList<>();
                    for (int i = 0; i < ieraksti.size(); i++) if (ieraksti.get(i).dabutAutoru().equals(apmekletajs.dabutVardu())) manasPublikacijas.add(ieraksti.get(i));
                    if (manasPublikacijas.size() == 0) JOptionPane.showMessageDialog(null,"Tev nav publikāciju, ko dzēst!");
                    else {
                        String[] izvelesDzest = new String[manasPublikacijas.size()];
                        for (int i = 0; i < manasPublikacijas.size(); i++) izvelesDzest[i] = manasPublikacijas.get(i).dabutNumuru() + ". " + manasPublikacijas.get(i).dabutVirsrakstu();
                        String izvele = (String) JOptionPane.showInputDialog(null,"Izvēlies publikāciju, kuru dzēst:","Publikācijas dzēšana",JOptionPane.PLAIN_MESSAGE,null,izvelesDzest,izvelesDzest[0]);
                        if (izvele != null) {
                            for (int i = 0; i < manasPublikacijas.size(); i++) {
                                String nosaukums = manasPublikacijas.get(i).dabutNumuru() + ". " + manasPublikacijas.get(i).dabutVirsrakstu();
                                if (izvele.equals(nosaukums)) { ieraksti.remove(manasPublikacijas.get(i)); apmekletajs.lietotPublikacijuSkaitu(apmekletajs.dabutPublikacijuSkaitu() - 1); JOptionPane.showMessageDialog(null,"Publikācija izdzēsta!"); break; }
                            }
                        }
                    }
                    break;
                case "Apskatīt savu profilu":
                    JOptionPane.showMessageDialog(null,apmekletajs.paraditProfilu());
                    break;
                case "Mainīt e-pastu":
                    String jaunsEpasts = JOptionPane.showInputDialog("Ievadi jauno e-pasta adresi:");
                    if (jaunsEpasts != null && jaunsEpasts.contains("@") && jaunsEpasts.contains(".")) { apmekletajs.lietotEpastu(jaunsEpasts.trim()); JOptionPane.showMessageDialog(null,"E-pasts veiksmīgi nomainīts!"); }
                    else if (jaunsEpasts != null) JOptionPane.showMessageDialog(null,"Nepareizi ievadīts e-pasts!");
                    break;
            }
        } while (!izveletaDarbiba.equals("Iziet no profila"));
    }
    

    public static void administratoraIzvele(Administrators administrators, ArrayList<Apmekletajs> apmekletaji, ArrayList<VietnesIeraksts> ieraksti) {
        String[] izveles = {"Apskatīt apmeklētājus","Dzēst apmeklētāju","Apskatīt visas publikācijas","Dzēst publikāciju","Vietnes statistika","Apskatīt manu profilu","Iziet"};
        String izveletaDarbiba;
        do {
            izveletaDarbiba = (String) JOptionPane.showInputDialog(null,"Izvēlies administratora darbību:","Administratora panelis",JOptionPane.PLAIN_MESSAGE,null,izveles,izveles[0]);
            if (izveletaDarbiba == null) izveletaDarbiba = "Iziet";
            switch (izveletaDarbiba) {
                case "Iziet": break;
                case "Apskatīt apmeklētājus":
                    administrators.palielinatDarbibuSkaitu();
                    if (apmekletaji.size() == 0) JOptionPane.showMessageDialog(null,"Vietnē nav reģistrētu apmeklētāju!");
                    else {
                        String teksts = "";
                        for (int i = 0; i < apmekletaji.size(); i++) teksts += apmekletaji.get(i).paraditProfilu() + "\n\n";
                        JOptionPane.showMessageDialog(null,teksts);
                    }
                    break;
                case "Dzēst apmeklētāju":
                    administrators.palielinatDarbibuSkaitu();
                    if (apmekletaji.size() == 0) JOptionPane.showMessageDialog(null,"Nav apmeklētāju, ko dzēst!");
                    else {
                        String[] vardi = new String[apmekletaji.size()];
                        for (int i = 0; i < apmekletaji.size(); i++) vardi[i] = apmekletaji.get(i).dabutVardu();
                        String dzestaisVards = (String) JOptionPane.showInputDialog(null,"Izvēlies apmeklētāju, kuru dzēst:","Apmeklētāju dzēšana",JOptionPane.PLAIN_MESSAGE,null,vardi,vardi[0]);
                        if (dzestaisVards != null) {
                            int apstiprinajums = JOptionPane.showConfirmDialog(null,"Vai tiešām vēlies dzēst šo apmeklētāju?","Dzēšanas apstiprinājums",JOptionPane.YES_NO_OPTION);
                            if (apstiprinajums == JOptionPane.YES_OPTION) {
                                for (int i = 0; i < apmekletaji.size(); i++) if (apmekletaji.get(i).dabutVardu().equals(dzestaisVards)) { apmekletaji.remove(i); break; }
                                for (int i = ieraksti.size() - 1; i >= 0; i--) if (ieraksti.get(i).dabutAutoru().equals(dzestaisVards)) ieraksti.remove(i);
                                JOptionPane.showMessageDialog(null,"Apmeklētājs un viņa publikācijas izdzēstas!");
                            }
                        }
                    }
                    break;
                case "Apskatīt visas publikācijas":
                    administrators.palielinatDarbibuSkaitu();
                    if (ieraksti.size() == 0) JOptionPane.showMessageDialog(null,"Vietnē vēl nav nevienas publikācijas!");
                    else {
                        String teksts = "";
                        for (int i = 0; i < ieraksti.size(); i++) teksts += ieraksti.get(i).paraditIerakstu() + "\n\n";
                        JOptionPane.showMessageDialog(null,teksts);
                    }
                    break;
                case "Dzēst publikāciju":
                    administrators.palielinatDarbibuSkaitu();
                    if (ieraksti.size() == 0) JOptionPane.showMessageDialog(null,"Nav publikāciju, ko dzēst!");
                    else {
                        String[] izvelesDzest = new String[ieraksti.size()];
                        for (int i = 0; i < ieraksti.size(); i++) izvelesDzest[i] = ieraksti.get(i).dabutNumuru() + ". " + ieraksti.get(i).dabutVirsrakstu() + " (" + ieraksti.get(i).dabutAutoru() + ")";
                        String izvele = (String) JOptionPane.showInputDialog(null,"Izvēlies publikāciju, kuru dzēst:","Publikācijas dzēšana",JOptionPane.PLAIN_MESSAGE,null,izvelesDzest,izvelesDzest[0]);
                        if (izvele != null) {
                            for (int i = 0; i < ieraksti.size(); i++) {
                                String nosaukums = ieraksti.get(i).dabutNumuru() + ". " + ieraksti.get(i).dabutVirsrakstu() + " (" + ieraksti.get(i).dabutAutoru() + ")";
                                if (izvele.equals(nosaukums)) {
                                    String autors = ieraksti.get(i).dabutAutoru();
                                    ieraksti.remove(i);
                                    for (int j = 0; j < apmekletaji.size(); j++) if (apmekletaji.get(j).dabutVardu().equals(autors)) { apmekletaji.get(j).lietotPublikacijuSkaitu(apmekletaji.get(j).dabutPublikacijuSkaitu() - 1); break; }
                                    JOptionPane.showMessageDialog(null,"Publikācija veiksmīgi izdzēsta!"); break;
                                }
                            }
                        }
                    }
                    break;
                case "Vietnes statistika":
                    administrators.palielinatDarbibuSkaitu();
                    JOptionPane.showMessageDialog(null,"Vietnes statistika:\n\nReģistrētie apmeklētāji: " + apmekletaji.size() + "\nPublikāciju skaits: " + ieraksti.size());
                    break;
                case "Apskatīt manu profilu":
                    JOptionPane.showMessageDialog(null,administrators.paraditProfilu());
                    break;
            }
        } while (!izveletaDarbiba.equals("Iziet"));
    }
}
