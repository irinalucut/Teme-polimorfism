public class CalatoriA extends Vagon {
    private int capPasageri;
    
    public CalatoriA( int nrColetePostale){
        super( nrColetePostale = 300);
        this.capPasageri= 40;
    }
    public void deschidereaUsilor(){
        System.out.println("Usile s-au deschis");
    }
     public void inchidereaUsilor(){
        System.out.println("Usile s-au inchis");
    }
    public String getTip() {
        return "CalatoriA";
    }



}
