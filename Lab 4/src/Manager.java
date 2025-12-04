public class Manager extends Angajat {
    private int nrAngajati;
    public int bonus;

    public Manager(String nume, double salariu, int varsta, int nrAngajati, int bonus) {
        super(nume, salariu, varsta);
        this.nrAngajati = nrAngajati;
        this.bonus = bonus;
    }

    public int getNrAngajati() { return nrAngajati; }
    public void setNrAngajati(int nrAngajati) { this.nrAngajati = nrAngajati; }

    public void afisareDetalii() {
        System.out.println("Manager " + getNume() + " conduce " + nrAngajati + " angajati.");
    }

    public double calculeazaBonus(int bonus) {
        double bonusCalculat = getSalariu() * 0.2 + bonus * nrAngajati;
        double salariuTotal = getSalariu() + bonusCalculat;  // adaugă salariul de bază
        System.out.println("Manager " + getNume() + " are salariul total " + salariuTotal
                + " după bonus pentru " + nrAngajati + " angajați.");
        return salariuTotal;
             }
    }
