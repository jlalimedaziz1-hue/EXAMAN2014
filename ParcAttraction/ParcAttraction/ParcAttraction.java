public class ParcAttraction {
    private String nom;
    private Attraction[] lesAttractions;
    private int nb_attraction;
    private int taille;

    public ParcAttraction(String nom, int taille) {
        this.nom = nom;
        this.taille = taille;
        this.lesAttractions = new Attraction[taille];
        this.nb_attraction = 0;
    }

    public void ajouteAttraction(Attraction a) {
        if (nb_attraction < taille) {
            lesAttractions[nb_attraction] = a;
            nb_attraction++;
        } else {
            System.out.println("Erreur : le parc est plein, impossible d'ajouter l'attraction.");
        }
    }

    public float getRecette() {
        float total = 0;
        for (int i = 0; i < nb_attraction; i++) {
            total += lesAttractions[i].getRecette();
        }
        return total;
    }

    public void affiche() {
        System.out.println("Parc d'attractions : " + nom);
        for (int i = 0; i < nb_attraction; i++) {
            Attraction a = lesAttractions[i];
            System.out.println("-------------------------");
            System.out.println("Nom : " + a.getNom());
            System.out.println("Condition d'accès : " + a.getCondition());
            System.out.println("Recette : " + a.getRecette() + " DT");
        }
    }
}
