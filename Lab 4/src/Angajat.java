public class Angajat {
    private String nume;
    private double salariu;
    private int varsta;

    public Angajat(String nume, double salariu, int varsta) {
        this.nume = nume;
        this.salariu = salariu;
        this.varsta = varsta;
    }

    public String getNume() { return nume; }
    public double getSalariu() { return salariu; }
    public int getVarsta() { return varsta; }

    public void setNume(String nume) { this.nume = nume; }
    public void setSalariu(double salariu) { this.salariu = salariu; }
    public void setVarsta(int varsta) { this.varsta = varsta; }

    public void afisareDetalii() {
        System.out.println("Angajatul " + nume + " are " + varsta + " ani si salariul " + salariu);
    }

    public double calculeazaBonus() {
        return salariu * 0.05;
    }
}
