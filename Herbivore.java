public class Herbivore extends Dinosaure {
    int quantiteVegetaux;

    public Herbivore(String nom, String espece, Double poids, int age, int enclos, int quantiteVegetaux){
        super(nom, espece, poids,age, enclos);
        this.quantiteVegetaux = quantiteVegetaux; 
    }
    public int getQuantiteVegetaux(){
        return this.quantiteVegetaux;
    }
    @Override 
    public String crier(){
        return "L'herbivore crie";
    }
}
