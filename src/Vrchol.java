import java.util.ArrayList;

public class Vrchol {
    private int cisloVrcholu;
    private int t;

    private Vrchol x;
    private boolean jeDefinitivna;
    private boolean jeRiadiaci;
    private int degree;
    private int cas;
    private int najskorsiZaciatok;
    private int najneskorsiKoniec;

    private ArrayList<OrHrana> hranyVychadzajuce;   //hrany, ktore idu z vrcholu a potom prehladavt len tento arraylist
    private ArrayList<OrHrana> hranyVchadzajuce;
    public Vrchol(int cisloVrcholu) {
        this.jeRiadiaci = false;
        this.cisloVrcholu = cisloVrcholu;

        this.hranyVychadzajuce = new ArrayList<OrHrana>();
        this.hranyVchadzajuce = new ArrayList<OrHrana>();
    }

    public int getCisloVrcholu() {
        return cisloVrcholu;
    }

    public String toString() {
        return "" + cisloVrcholu;

    }

    public int getT() {
        return t;
    }

    public Vrchol getX() {
        return x;
    }

    public void setT(int t) {
        this.t = t;
    }

    public void setX(Vrchol x) {
        this.x = x;
    }

    public boolean getJeRiadiaci() {
        return jeRiadiaci;
    }

    public void setJeRiadiaci() {
        this.jeRiadiaci = true;
    }

    public void pridajHranu(OrHrana hrana) {
        this.hranyVychadzajuce.add(hrana);
    }
    public void pridajHranuVchadzajuce(OrHrana hrana) {
        this.hranyVchadzajuce.add(hrana);
        this.degree = this.hranyVchadzajuce.size();
    }

    public Iterable<OrHrana> getHranyVychadzajuce() {
        return this.hranyVychadzajuce;
    }
    public Iterable<OrHrana> getHranyVchadzajuce() {
        return this.hranyVchadzajuce;
    }
    public int getDegree() {
        return this.degree;
    }

    public void uberDegree() {
        if (this.degree - 1 >= 0) {
            this.degree -= 1;
        }
    }

    public int getCas() {
        return cas;
    }

    public void setCas(int cas) {
        this.cas = cas;
    }

    public int getNajneskorsiKoniec() {
        return najneskorsiKoniec;
    }

    public void setNajneskorsiKoniec(int najneskorsiKoniec) {
        this.najneskorsiKoniec = najneskorsiKoniec;
    }

    public int getNajskorsiZaciatok() {
        return najskorsiZaciatok;
    }

    public void setNajskorsiZaciatok(int najskorsiZaciatok) {
        this.najskorsiZaciatok = najskorsiZaciatok;
    }
}
