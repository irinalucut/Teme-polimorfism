public class Main {
    public static void main (String[]args){
        Tren t1 = new Tren();
        t1.addVagon(new CalatoriA(300));
        t1.addVagon(new CalatoriB(400));
        
        Tren t2 = new Tren();
        t2.addVagon(new Marfa(400));
        t2.addVagon(new CalatoriB(300));
        
        System.out.println("Vagoanele din tren1:");
        t1.afiseazaVagoane();


        System.out.println("Vagoanele din tren2:");
        t2.afiseazaVagoane();

        
        if (t1.equals(t2)) {

            System.out.println("Trenurile sunt egale");
        } else {

            System.out.println("Trenurile NU sunt egale");
        }

        System.out.println("Colete tren1: " + t1.totalColete());
        System.out.println("Colete tren2: " + t2.totalColete());
    }
}
    
