public class Main {
    public static void main(String[] args) {

        ColectieGreutati c = new ColectieGreutati(10);

        Simple s1 = new Simple(10);
        Simple s2 = new Simple(20);

        Dubla d = new Dubla(s1, s2);

        Multiple m = new Multiple(10);
        m.adauga(s1);
        m.adauga(d);
        m.adauga(new Simple(30));

        c.adauga(s1);
        c.adauga(s2);
        c.adauga(d);
        c.adauga(m);

        System.out.println("Media colectiei este:  " + c.medie());
    }
}
    
