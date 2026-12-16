public class Volant extends Carnivore{ 
    double envergure ;

    public Volant(String nom,String espece, Double poids, int age , int enclos, int dangerosite,double envergure ){
        super(nom, espece, poids,age,enclos, dangerosite);
        this.envergure = envergure;
    }
    @Override
    public String crier(){
        return super.crier () + "CROUACROUA";
    }

}