public class Main {
    public static void main(String[] args) {
        Angajat angajat = new Angajat("Artur Binzari", 20000, 20);
        Manager manager = new Manager("Ivan Monaco", 25000, 20, 20, 5);
        Developer developer = new Developer("Dima Sevcenco", 22000, 20, 4, 6);

        angajat.afisareDetalii();
        manager.afisareDetalii();
        developer.afisareDetalii();

        manager.calculeazaBonus(3);
        developer.calculeazaBonus(5);
    }
}
