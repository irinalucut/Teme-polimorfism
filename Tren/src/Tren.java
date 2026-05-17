public class Tren {
     private Vagon[] vagoane;
     private int nrVagoane;

      public Tren() {
         this.vagoane = new Vagon[15];
         this.nrVagoane = 0;
     }

     public Tren(Vagon[] vagoane) {
         this.vagoane = vagoane;
         if(vagoane.length > 15) {
                System.out.println("Trenul nu poate avea mai mult de 15 vagoane.");
         }
     }
     public void addVagon( Vagon v){
        if (nrVagoane < vagoane.length) {
            vagoane[nrVagoane] = v;
            nrVagoane++;
        }
     }
     public int totalColete() {

        int suma = 0;
        for (int i = 0; i < nrVagoane; i++) {
        suma += vagoane[i].getNrColetePostale();
    }
      

        return suma;
    }
     public boolean equals(Tren altTren) {
        return this.totalColete() == altTren.totalColete();
    }
     public void afiseazaVagoane() {

    for (int i = 0; i < nrVagoane; i++) {
        System.out.println(vagoane[i].getTip());
    }

}


}
