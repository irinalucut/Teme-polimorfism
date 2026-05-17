public class ColectieGreutati {
    private Greutate[] greutati;
    private int nrGreutati;

    public ColectieGreutati(int capacitateMaxima) {
        greutati = new Greutate[capacitateMaxima];
        nrGreutati = 0;
    }
    public void adauga(Greutate g) {
        if (nrGreutati < greutati.length) {
            greutati[nrGreutati++] = g;
        }
    }
    public double medie(){
         if (nrGreutati == 0) return 0;

        int suma = 0;

        for (int i = 0; i < nrGreutati; i++) {
            suma += greutati[i].capacitate();
        }

        return (double) suma / nrGreutati;
    }

}
