public class Main {
    public static void main(String[] args) {
        ParcAttraction parc = new ParcAttraction("Carthage Land", 5);

        Attraction montagnesRusses =
            new Attraction("Montagnes russes", 12.5, new ConditionAge(12));
        Attraction carrousel =
            new Attraction("Carrousel", 5.0, new ConditionAge(3));

        parc.ajouteAttraction(montagnesRusses);
        parc.ajouteAttraction(carrousel);

        Personne p1 = new Personne("Ali", 18, 170);
        Personne p2 = new Personne("Sami", 8, 125);

        try {
            montagnesRusses.utilise(p1);
            carrousel.utilise(p2);
        } catch (AccesInterditException e) {
            System.out.println(e.getMessage());
        }

        parc.affiche();
        System.out.println("Recette totale du parc : " + parc.getRecette() + " DT");
    }
}
