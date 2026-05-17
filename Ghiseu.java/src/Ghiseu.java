public class Ghiseu {
    public static void main(String[] args) {
        Contribuabil c1 = new Contribuabil("Ion Popescu", "1234567890123");
        Proprietate p1 = new Cladire(new Adresa("Strada Libertatii", 10), 100);
        Proprietate p2 = new Teren(new Adresa("Strada Unirii", 5), 200, Rang.I);
        c1.adaugaProprietate(p1);
        c1.adaugaProprietate(p2);
        System.out.println(c1);
    }
}
