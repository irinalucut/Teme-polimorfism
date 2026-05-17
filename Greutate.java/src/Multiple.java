public class Multiple extends Greutate {
    private Greutate[] elemente;
    private int nrElemente;

    public Multiple( int capacitateMaxima) {
        elemente = new Greutate[capacitateMaxima];
        nrElemente = 0;
    }
        public void adauga(Greutate g) {
        if (nrElemente < elemente.length) {
            elemente[nrElemente++] = g;
        }
    }
        public int capacitate() {

        int suma = 0;

        for (int i = 0; i < nrElemente; i++) {
            suma += elemente[i].capacitate();
        }

        return suma;
    }
}

