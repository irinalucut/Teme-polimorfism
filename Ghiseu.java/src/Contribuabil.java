import java.util.ArrayList;
public class Contribuabil {
    private String nume, cnp;
    private ArrayList<Proprietate> proprietati;

    public Contribuabil(String nume, String cnp) {
        this.nume = nume;
        this.cnp = cnp;
        this.proprietati = new ArrayList<>();
    }
    public void adaugaProprietate(Proprietate p) {
        proprietati.add(p);
    }
    public String toString(){
        String output = "Contribuabil: " + nume + ", CNP: " + cnp + "\n";
        double sumaTotala = 0;
        output += "Proprietati:\n";
        for(Proprietate p : proprietati) {
            output += p;
            sumaTotala += p.calculImpozit();
        }
        output += "\nSuma totala: " + sumaTotala + " lei\n";
        return output;
    }

}