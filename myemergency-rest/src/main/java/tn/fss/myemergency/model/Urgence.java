package tn.fss.myemergency.model;

/**
 * Entité Urgence : une ligne de la table urgence (historique des interventions).
 * Jersey (JSON-B) la convertit automatiquement en JSON et inversement.
 */
public class Urgence {
    private int id;
    private String reference;
    private String description;
    private String localisation;
    private int priorite;
    private String service;
    private String statut;
    private String message;
    private String dateCreation;   // format AAAA-MM-JJ HH:MM:SS, rempli par la base

    public Urgence() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocalisation() { return localisation; }
    public void setLocalisation(String localisation) { this.localisation = localisation; }

    public int getPriorite() { return priorite; }
    public void setPriorite(int priorite) { this.priorite = priorite; }

    public String getService() { return service; }
    public void setService(String service) { this.service = service; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getDateCreation() { return dateCreation; }
    public void setDateCreation(String dateCreation) { this.dateCreation = dateCreation; }
}
