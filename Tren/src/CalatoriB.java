public class CalatoriB extends Vagon {
    private int capPasageri;

     public CalatoriB(int nrColetePostale){
        super(nrColetePostale=400);
        this.capPasageri= 50;
    }
    public void blocareaGeamurilor(){
        System.out.println("Geamurile s-au blocat");
    }
    public String getTip() {
        return "CalatoriB";
    }
}
