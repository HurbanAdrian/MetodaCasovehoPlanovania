import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class DiGraf {
    private ArrayList<Vrchol> vrcholy;
    private ArrayList<OrHrana> orHrany;
    private ArrayList<Vrchol> monotonneOcislovane = new ArrayList<>();
    private boolean jeMozneMonotonne;
    public static final int NEKONECNO = 9999; //Integer.max_VALUE / 2 by mohlo byt tiez

    public DiGraf() {
        this.vrcholy = new ArrayList<Vrchol>();
        this.orHrany = new ArrayList<OrHrana>();
        this.jeMozneMonotonne = false;

    }

    public DiGraf(int pocetVrcholov) {
        this.vrcholy = new ArrayList<Vrchol>();
        this.orHrany = new ArrayList<OrHrana>();

        for (int i = 1; i <= pocetVrcholov; i++) {
            Vrchol x = new Vrchol(i);
            this.vrcholy.add(x);

        }
    }
    public ArrayList<Vrchol> getVrcholy() {
        return vrcholy;
    }

    public ArrayList<OrHrana> getHrany() {
        return orHrany;
    }

    public void printInfo() {
        System.out.println("Pocet vrcholov: " + vrcholy.size());
        System.out.println("Pocet hran: " + orHrany.size());
    }

    public Vrchol najdiVrchol(int v) {
        return vrcholy.get(v-1);
    }

    //ked z inym grafom robit vytvoris novy subor, ako napr. graf3 teraz
    public static DiGraf nacitajSubor(String nazovSuboru) throws FileNotFoundException {
        Scanner sc = new Scanner(new FileInputStream(nazovSuboru));
        int pocetVrcholov = 1;
        int pocetHran = 0;
        //najskor len preskenovat

        while (sc.hasNext()) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int c = sc.nextInt();

            pocetHran++;
            //2 zapisy rozne ifov
            if (u > pocetVrcholov) {
                pocetVrcholov = u;
            }
            if (v > pocetVrcholov) pocetVrcholov = v;
        }
        sc.close();

        //a az potom zacat pridavat do grafu
        DiGraf g = new DiGraf(pocetVrcholov);

        sc = new Scanner(new FileInputStream(nazovSuboru));
        while (sc.hasNext()) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int c = sc.nextInt();

            OrHrana h = new OrHrana(g.najdiVrchol(u), g.najdiVrchol(v), c);
            g.orHrany.add(h);

        }
        sc.close();
        for (Vrchol vrchol : g.getVrcholy()) {
            for (OrHrana hrana : g.getHrany()) {
                if (hrana.getZac().getCisloVrcholu() == vrchol.getCisloVrcholu()) {
                    vrchol.pridajHranu(hrana);
                    //System.out.println(vrchol.getCisloVrcholu() + " ma hranu " + hrana.getKon().getCisloVrcholu());
                }
                if (hrana.getKon().getCisloVrcholu() == vrchol.getCisloVrcholu()) {
                    vrchol.pridajHranuVchadzajuce(hrana);
                    //System.out.println("Do vrcholu " + vrchol.getCisloVrcholu() + " vchadza " + hrana.getZac().getCisloVrcholu());
                }
            }
        }

        return g;
    }

    public void nacitajVrhcolyACasy(String nazovSuboru) throws FileNotFoundException {
        Scanner sc = new Scanner(new FileInputStream(nazovSuboru));

        while (sc.hasNext()) {
            int vrcholPremenna = sc.nextInt();
            int cas = sc.nextInt();
            //kontrolujeme kazdy vrchol a nastavime im cas
            for (Vrchol vrchol : this.vrcholy) {
                if (vrchol.getCisloVrcholu() == vrcholPremenna) {
                    vrchol.setCas(cas);
                    //System.out.println(vrchol.getCisloVrcholu() + " ma cas " + cas);
                    break;
                }
            }
        }
    }

    public void printVrcholy() {
        System.out.print("V = {");
        boolean prvy = true;
        for (Vrchol v : this.vrcholy) {
            if (prvy) prvy = false;
            else System.out.print(",");

            System.out.print("" + v.toString());
        }
        System.out.println("}");
    }

    public void printHrany() {
        System.out.print("H = {");
        boolean prvy = true;
        for (OrHrana h : this.orHrany) {
            if (prvy) prvy = false;
            else System.out.print(",");

            System.out.print("" + h);   //malo by to automaticky ked vie ze potrebuje String
        }
        System.out.println("}");

    }

    public void monotonneOcislovanie() {
        //nastavenie prvych vrcholov s 0 deg
        for (Vrchol vrchol : this.vrcholy) {
            if (vrchol.getDegree() == 0) {
                monotonneOcislovane.add(vrchol);
            }
        }
        //prechadzanie nastavenych vrcholov, hran ktore z nich idu a ubereme z vrcholov co odtial vychadzaju 1 deg, pokial maju 0 deg tak ich pridame do ArrayListu
        for (int i = 0; i < monotonneOcislovane.size(); i++) {
            for (OrHrana hrana : monotonneOcislovane.get(i).getHranyVychadzajuce()) {
                for (Vrchol vrchol1 : this.vrcholy) {
                    if (hrana.getKon().getCisloVrcholu() == vrchol1.getCisloVrcholu()) {
                        vrchol1.uberDegree();
                        if (vrchol1.getDegree() == 0) {
                            monotonneOcislovane.add(vrchol1);
                        }
                    }
                }

            }
        }
        //kontrola ci je mozne ho monotonne ocislovat a vypis
        if (this.vrcholy.size() == monotonneOcislovane.size()) {
            System.out.println("Graf je monotonne ocislovany:");
            System.out.print("{");
            for (int i = 0; i < monotonneOcislovane.size(); i++) {
                System.out.print(monotonneOcislovane.get(i) + " ");
            }
            System.out.println("}");
            this.jeMozneMonotonne = true;
        } else {
            System.out.println("Monotonne ocislovanie neexistuje, graf nie je acyklicky");
            this.jeMozneMonotonne = false;
        }
    }



    public void printZnacky() {
        System.out.println("Znacky vrcholov:");
        for (Vrchol v : vrcholy) {
            System.out.println("vrchol " + v + " znacka t = " + v.getT() + " ,znacka x = " + v.getX());
        }
    }

    public void metodaCasovehoPlanovania() {
        //krok 1 monotonne ocislovanie
        this.monotonneOcislovanie();
        if (jeMozneMonotonne) {
            //predpokladame ze najskor mozny zaciatok je 0 pre vsetky
            for (Vrchol vrchol : this.vrcholy) {
                vrchol.setNajskorsiZaciatok(0);
            }
            //najskorsi zaciatok nastavime pre vrcholy
            for (int i = 0; i < this.monotonneOcislovane.size(); i++) {
                for (OrHrana orHrana : this.monotonneOcislovane.get(i).getHranyVychadzajuce()) {
                    if (orHrana.getKon().getNajskorsiZaciatok() < this.monotonneOcislovane.get(i).getCas() + this.monotonneOcislovane.get(i).getNajskorsiZaciatok()) {
                        orHrana.getKon().setNajskorsiZaciatok(this.monotonneOcislovane.get(i).getCas() + this.monotonneOcislovane.get(i).getNajskorsiZaciatok());
                        int premenna = this.monotonneOcislovane.get(i).getCas() + this.monotonneOcislovane.get(i).getNajskorsiZaciatok();
                        //System.out.println(orHrana.getKon().getCisloVrcholu() + " sa zmenil najaskorsiZac na " + premenna);
                    }
                }
            }

            //predpokladame ze najneskor mozny koniec je MAX z najskorMoznehoZacitaku + casu - Tu hladame
            int casVykonania = 0;
            for (Vrchol vrchol : this.vrcholy) {
                int koniec = vrchol.getCas() + vrchol.getNajskorsiZaciatok();
                casVykonania = Math.max(casVykonania, koniec);
            }
            //nastavenie pre kazdy vrchol MAX
            //System.out.println("Max je " + casVykonania);
            for (Vrchol vrchol : this.vrcholy) {
                vrchol.setNajneskorsiKoniec(casVykonania);
            }
            //najneskorsi koniec nastavime, ako by mohlo najdlhsie trvat
            for (int i = this.monotonneOcislovane.size(); i > 0; i--) {
                for (OrHrana orHrana : this.monotonneOcislovane.get(i - 1).getHranyVchadzajuce()) {
                    if (orHrana.getZac().getNajneskorsiKoniec() > this.monotonneOcislovane.get(i - 1).getNajneskorsiKoniec() - this.monotonneOcislovane.get(i - 1).getCas()) {
                        orHrana.getZac().setNajneskorsiKoniec(this.monotonneOcislovane.get(i - 1).getNajneskorsiKoniec() - this.monotonneOcislovane.get(i - 1).getCas());
                        int premenna = this.monotonneOcislovane.get(i - 1).getNajneskorsiKoniec() - this.monotonneOcislovane.get(i - 1).getCas();
                        //System.out.println(orHrana.getZac().getCisloVrcholu() + " sa zmenil najNeskorsi na " + premenna);
                    }
                }
            }

            //vystup, vypis
            System.out.println("-----------------------------------------------------------------");
            System.out.println("Vrchol--Cas--NajskorsiZaciatok--NajneskorsiKoniec--Rozdiel");
            System.out.println("-----------------------------------------------------------------");
            for (Vrchol vrchol : this.vrcholy) {
                int rozdiel = vrchol.getNajneskorsiKoniec() - vrchol.getNajskorsiZaciatok() - vrchol.getCas();
                System.out.print(vrchol.getCisloVrcholu() + "--" + vrchol.getCas() + "--" + vrchol.getNajskorsiZaciatok() + "--" + vrchol.getNajneskorsiKoniec() + "--" + rozdiel);
                if (rozdiel == 0) {
                    System.out.println("     JE kriticka cinnost");
                } else {
                    System.out.println("     NIE JE kriticka cinnost");
                }
            }
        } else {
            System.out.println("Monotonne nefunguje, cize nejde ani casovov naplanovat");
        }
    }

}
