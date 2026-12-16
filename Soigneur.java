public class Soigneur {
    String nom;
    String matricule; 
    public Soigneur(String nom, String matricule ){
        this.nom = nom;
        this.matricule = matricule; 
    }
    public void nourrir(Herbivore h ){
        System.out.println(this.nom + " donne " + h.quantiteVegetaux 
                           + " kg de végétaux à " + h.getNom());
    }
    public void nourrir(Carnivore c){
        System.out.println(this.nom + " donne" + c.besoinQuotidienviande() +" kg de viande a "+ c.getNom());
    }
    public void nourrir(Carnivore c, double quantite){
        System.out.println(this.nom + " donne" + (quantite *  c.besoinQuotidienviande() ) +" kg de viande a "+ c.getNom());
    }
    public void nourrir(Dinosaure d){ 
        System.out.println(this.nom +" donne "+ d.besoinQuotidienviande() +" a " + d.getNom());
    }
    public void nourrir(Herbivore h , int nbRepas){
        System.out.println(this.nom + " donne " + (nbRepas*h.quantiteVegetaux) +"kg a " + h.getNom());
    } 
    
}
