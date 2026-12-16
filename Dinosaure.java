public class Dinosaure {
    String nom; 
    String espece;
    Double poids ; 
    int age ; 
    int enclos ;

    public Dinosaure(String nom,String espece, Double poids, int age , int enclos){
        this.nom = nom;
        this.espece = espece; 
        this.poids = poids;
        this.age = age ; 
        this.enclos = enclos;
    }
    public Dinosaure(String nom,String espece, Double poids, int enclos){
        this.nom = nom;
        this.espece = espece; 
        this.poids = poids;
        this.age = 0 ; 
        this.enclos = enclos;
    }
    public String getNom(){
        return this.nom;
    }
    public String getEspece(){
        return this.espece;
    }
    public Double getPoids(){
        return this.poids;
    }
    public int getAge(){
        return this.age;
    }
    public int getEnclos(){
        return this.enclos;
    }
    public String crier(){
        return "Le dinosaure émet un son etrange ..." ; 
    }
    public double besoinQuotidienviande(){
        return 0.0;
    }
}
