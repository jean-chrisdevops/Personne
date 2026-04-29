public class Personne {
    // Variable statique : commune à toutes les instances (un seul compteur pour tous)
    public static int nbInstances = 0;
    // Variable d'instance : propre à chaque objet (chaque personne a son compteur)
    public int nbLocal = 0;
    // Constructeur
    public Personne() {
        nbInstances++; // On incrémente le compteur global
        nbLocal++;     // On incrémente le compteur de l'objet spécifique
    }
    public static void main(String[] args) {
        // Création de 4 instances
        Personne personne1 = new Personne();
        Personne personne2 = new Personne();
        Personne personne3 = new Personne();
        Personne personne4 = new Personne();
        // Affichage des valeurs pour la 4ème personne
        // nbLocal affichera 1 (car il a été créé une seule fois pour cet objet)
        // nbInstances affichera 4 (car le constructeur a été appelé 4 fois au total)
        System.out.println("Valeurs pour personne4 : (" + personne4.nbLocal + "," + Personne.nbInstances + ")");
        // Petit bonus pour prouver la différence :
        System.out.println("Valeur nbInstances via personne1 : " + personne1.nbInstances);
    }
}
