public class Attraction {
    private String nom;
    private double cout;
    private ConditionAge condition;
    private int nbPersonnes;
    private double recette;

    public Attraction(String nom, double cout, ConditionAge condition) {
        this.nom = nom;
        this.cout = cout;
        this.condition = condition;
        this.nbPersonnes = 0;
        this.recette = 0.0;
    }

    public void affiche() {
        System.out.println("Attraction : " + nom);
        System.out.println("Coût : " + cout + " DT");
        System.out.println("Condition : " + condition);
        System.out.println("Nombre de personnes : " + nbPersonnes);
        System.out.println("Recette : " + recette + " DT");
    }

    public void utilise(Personne p) throws AccesInterditException {
        if (!condition.accesPossible(p)) {
            throw new AccesInterditException(
                "Accès interdit pour " + p.getNom() + " : âge insuffisant."
            );
        }

        nbPersonnes++;
        recette += cout;
    }

    public String getNom() {
        return nom;
    }

    public double getCout() {
        return cout;
    }

    public ConditionAge getCondition() {
        return condition;
    }

    public int getNbPersonnes() {
        return nbPersonnes;
    }

    public double getRecette() {
        return recette;
    }
}
