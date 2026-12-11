package metier;

/**
 * Levée quand une donnée envoyée par le client est invalide.
 * Quand elle sort d'une méthode du service web, Jakarta XML Web Services
 * la transforme automatiquement en SOAP Fault.
 */
public class UrgenceInvalideException extends Exception {
    public UrgenceInvalideException(String message) {
        super(message);
    }
}
