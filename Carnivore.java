public class Carnivore extends Dinosaure{
    int dangerosite ;
    public Carnivore(String nom,String espece, Double poids, int age , int enclos, int dangerosite){ 
        super(nom, espece, poids, enclos,age);
        this.dangerosite = dangerosite;
    }
    @Override 
    public double besoinQuotidienviande(){
        return 0.3*(this.poids);
    }
}
