package tn.fss.myemergency.model;

/**
 * Message d'erreur renvoyé au client en JSON : {"erreur": "..."}
 */
public class Message {
    private String erreur;

    public Message() {
    }

    public Message(String erreur) {
        this.erreur = erreur;
    }

    public String getErreur() { return erreur; }
    public void setErreur(String erreur) { this.erreur = erreur; }
}
