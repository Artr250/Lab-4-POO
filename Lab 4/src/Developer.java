public class Developer extends Angajat {
    private int nrProiecte;
    public int bonus;

    public Developer(String nume, double salariu, int varsta, int nrProiecte, int bonus) {
        super(nume, salariu, varsta);
        this.nrProiecte = nrProiecte;
        this.bonus = bonus;
    }

    public int getNrProiecte() { return nrProiecte; }
    public void setNrProiecte(int nrProiecte) { this.nrProiecte = nrProiecte; }

    public void afisareDetalii() {
        System.out.println("Developer " + getNume() + " lucreaza la " + nrProiecte + " proiecte.");
    }

    public double calculeazaBonus(int bonus) {
        double bonusCalculat = getSalariu() * 0.15 + bonus * nrProiecte;
        double salariuTotal = getSalariu() + bonusCalculat;  // adaugă salariul de bază
        System.out.println("Developer " + getNume() + " are salariul total " + salariuTotal
                + " după bonus pentru " + nrProiecte + " proiecte.");
        return salariuTotal;
    }

}

