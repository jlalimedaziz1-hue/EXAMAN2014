public class AccesInterditException extends Exception {
    public AccesInterditException() {
        super("Accès interdit à cette attraction.");
    }

    public AccesInterditException(String message) {
        super(message);
    }
}
