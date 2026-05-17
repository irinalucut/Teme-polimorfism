public class Dubla extends Greutate{
    private Greutate g1;
    private Greutate g2;

    public Dubla(Greutate g1, Greutate g2) {
        this.g1 = g1;
        this.g2 = g2;
    }

    public void setG1(Greutate g1) {
        this.g1 = g1;
    }

    public void setG2(Greutate g2) {
        this.g2 = g2;
    }
    
    public int capacitate() {
        return g1.capacitate() + g2.capacitate();
    }
}
