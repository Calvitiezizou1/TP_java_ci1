public class main {
    public static void main(String[] args) {
        Soigneur soigneur = new Soigneur("yo", "Matricule");
        Carnivore d = new Carnivore("Rexy", "T-Rex" , 8000.0, 12, 1, 10);
        soigneur.nourrir(d);
        soigneur.nourrir((Carnivore) d ,100.1);
    }
}
