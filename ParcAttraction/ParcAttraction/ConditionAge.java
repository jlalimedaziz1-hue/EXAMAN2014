public class ConditionAge implements ConditionAcces {
    private int AgeMin;

    public ConditionAge(int ageMin) {
        this.AgeMin = ageMin;
    }

    public int getAgeMin() {
        return AgeMin;
    }

    @Override
    public boolean accesPossible(Personne p) {
        return p.getAge() > AgeMin;
    }

    @Override
    public String toString() {
        return "Age minimum : " + AgeMin;
    }
}
